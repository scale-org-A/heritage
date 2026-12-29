package cn.iocoder.yudao.module.marketplace.service.order;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.marketplace.controller.app.order.vo.*;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.*;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.order.*;
import cn.iocoder.yudao.module.marketplace.dal.mysql.*;
import cn.iocoder.yudao.module.marketplace.dal.mysql.order.*;
import cn.iocoder.yudao.module.member.api.address.MemberAddressApi;
import cn.iocoder.yudao.module.member.api.address.dto.MemberAddressRespDTO;
import cn.iocoder.yudao.module.product.api.sku.ProductSkuApi;
import cn.iocoder.yudao.module.product.api.sku.dto.*;
import cn.iocoder.yudao.module.product.api.spu.ProductSpuApi;
import cn.iocoder.yudao.module.product.api.spu.dto.ProductSpuRespDTO;
import cn.iocoder.yudao.module.product.enums.spu.ProductSpuStatusEnum;
import cn.iocoder.yudao.module.trade.api.cart.CartApi;
import cn.iocoder.yudao.module.trade.api.cart.dto.CartItemRespDTO;
import cn.iocoder.yudao.module.pay.api.notify.dto.PayOrderNotifyReqDTO;
import cn.iocoder.yudao.module.pay.api.order.PayOrderApi;
import cn.iocoder.yudao.module.pay.api.order.dto.PayOrderCreateReqDTO;
import cn.iocoder.yudao.module.pay.api.order.dto.PayOrderRespDTO;
import cn.iocoder.yudao.module.pay.enums.order.PayOrderStatusEnum;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.test.util.ReflectionTestUtils;
import cn.iocoder.yudao.module.marketplace.config.MarketplaceOrderProperties;
import cn.iocoder.yudao.module.marketplace.controller.admin.order.vo.MarketplaceMerchantOrderShipReqVO;
import cn.iocoder.yudao.module.marketplace.service.finance.MarketplaceFinanceService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MarketplaceOrderServiceImplTest {
    @Mock CartApi cartApi; @Mock ProductSkuApi skuApi; @Mock ProductSpuApi spuApi; @Mock MemberAddressApi addressApi;
    @Mock MarketplaceProductRelationMapper relationMapper; @Mock MarketplaceMerchantMapper merchantMapper; @Mock MarketplaceShopMapper shopMapper;
    @Mock MarketplaceOrderMapper orderMapper; @Mock MarketplaceMerchantOrderMapper merchantOrderMapper; @Mock MarketplaceOrderItemMapper itemMapper;
    @Mock PayOrderApi payOrderApi;
    @Mock MarketplaceFinanceService financeService;
    @InjectMocks MarketplaceOrderServiceImpl service;
    AtomicLong ids;

    @BeforeEach void setup() {
        ids = new AtomicLong(100);
        ReflectionTestUtils.setField(service, "orderProperties", new MarketplaceOrderProperties());
        lenient().doAnswer(i->{i.<MarketplaceOrderDO>getArgument(0).setId(ids.incrementAndGet());return 1;}).when(orderMapper).insert(any(MarketplaceOrderDO.class));
        lenient().doAnswer(i->{i.<MarketplaceMerchantOrderDO>getArgument(0).setId(ids.incrementAndGet());return 1;}).when(merchantOrderMapper).insert(any(MarketplaceMerchantOrderDO.class));
        lenient().doAnswer(i->{i.<MarketplaceOrderItemDO>getArgument(0).setId(ids.incrementAndGet());return 1;}).when(itemMapper).insert(any(MarketplaceOrderItemDO.class));
    }

    @Test void createSplitsTwoMerchantsAndIgnoresClientPrice() {
        mockTwoMerchantContext();
        AppMarketplaceOrderReqVO req=req(List.of(11L,12L),"multi-1");
        Long orderId=service.create(7L,req);
        assertNotNull(orderId);
        verify(merchantOrderMapper,times(2)).insert(any(MarketplaceMerchantOrderDO.class));
        ArgumentCaptor<MarketplaceOrderItemDO> items=ArgumentCaptor.forClass(MarketplaceOrderItemDO.class);
        verify(itemMapper,times(2)).insert(items.capture());
        assertEquals(Set.of(1000L,4000L),new HashSet<>(items.getAllValues().stream().map(MarketplaceOrderItemDO::getTotalAmount).toList()));
        verify(cartApi).deleteCartItems(7L,List.of(11L,12L));
        verify(skuApi).updateSkuStock(argThat(r->r.getItems().stream().map(ProductSkuUpdateStockReqDTO.Item::getIncrCount).toList().equals(List.of(-2,-1))));
    }

    @Test void duplicateRequestReturnsOriginalWithoutStockOrCartMutation() {
        AppMarketplaceOrderReqVO req=req(List.of(11L),"same");
        MarketplaceOrderDO existing=new MarketplaceOrderDO().setId(99L).setRequestHash(hash(req));
        when(orderMapper.selectByMemberAndRequestKey(7L,"same")).thenReturn(existing);
        assertEquals(99L,service.create(7L,req));
        verifyNoInteractions(skuApi,cartApi);
    }

    @Test void addressOwnershipIsDelegatedWithAuthenticatedMember() {
        mockTwoMerchantContext(); AppMarketplaceOrderReqVO req=req(List.of(11L,12L),"address");
        service.preview(7L,req);
        verify(addressApi).getAddress(88L,7L);
    }

    @Test void singleMerchantCreatesOneFulfillmentOrder() {
        mockSingleMerchantContext();
        service.create(7L, req(List.of(11L), "single-1"));
        verify(merchantOrderMapper, times(1)).insert(any(MarketplaceMerchantOrderDO.class));
        verify(itemMapper, times(1)).insert(any(MarketplaceOrderItemDO.class));
    }

    @Test void stockFailureDoesNotDeleteCart() {
        mockSingleMerchantContext();
        doThrow(new RuntimeException("stock insufficient")).when(skuApi).updateSkuStock(any());
        assertThrows(RuntimeException.class, () -> service.create(7L, req(List.of(11L), "stock-fail")));
        verify(cartApi, never()).deleteCartItems(anyLong(), anyCollection());
    }

    @Test void anotherMemberCannotReadOrder() {
        when(orderMapper.selectById(1L)).thenReturn(new MarketplaceOrderDO().setId(1L).setMemberId(7L));
        assertThrows(RuntimeException.class, () -> service.get(8L, 1L));
    }

    @Test void cancellationRestoresStockOnlyOnce() {
        MarketplaceOrderDO order=new MarketplaceOrderDO().setId(1L).setMemberId(7L).setStatus("WAIT_PAY");
        when(orderMapper.selectById(1L)).thenReturn(order,new MarketplaceOrderDO().setId(1L).setMemberId(7L).setStatus("CANCELLED"));
        when(orderMapper.closeWaitPay(1L,"changed mind")).thenReturn(1);
        when(itemMapper.selectByPlatformOrderId(1L)).thenReturn(List.of(new MarketplaceOrderItemDO().setSkuId(21L).setCount(2)));
        when(merchantOrderMapper.selectByPlatformOrderId(1L)).thenReturn(List.of(new MarketplaceMerchantOrderDO().setId(11L)));
        when(merchantOrderMapper.cancelAllWaitPay(1L)).thenReturn(1);
        AppMarketplaceOrderCancelReqVO req=new AppMarketplaceOrderCancelReqVO().setId(1L).setReason("changed mind");
        service.cancel(7L,req); service.cancel(7L,req);
        verify(skuApi,times(1)).updateSkuStock(argThat(r->r.getItems().get(0).getIncrCount()==2));
    }

    @Test void preparePaymentCreatesOnePayOrderFromServerAmount() {
        MarketplaceOrderDO order = waitingOrder(1L, 7L, 5000L);
        order.setCreateTime(java.time.LocalDateTime.now());
        when(orderMapper.selectById(1L)).thenReturn(order);
        when(payOrderApi.createOrder(any())).thenReturn(900L);
        when(payOrderApi.getOrder(900L)).thenReturn(payOrder(900L, order, 5000, PayOrderStatusEnum.WAITING.getStatus()));
        when(orderMapper.bindPayOrder(1L, 7L, 900L)).thenReturn(1);

        var result = service.preparePayment(7L, 1L, "127.0.0.1");

        assertEquals(900L, result.getPayOrderId());
        ArgumentCaptor<PayOrderCreateReqDTO> request = ArgumentCaptor.forClass(PayOrderCreateReqDTO.class);
        verify(payOrderApi).createOrder(request.capture());
        assertEquals(5000, request.getValue().getPrice());
        assertEquals(order.getOrderNo(), request.getValue().getMerchantOrderId());
        assertEquals(7L, request.getValue().getUserId());
    }

    @Test void paySuccessMovesPlatformAndAllMerchantOrdersOnce() {
        MarketplaceOrderDO order = waitingOrder(1L, 7L, 5000L).setPayOrderId(900L);
        when(orderMapper.selectByOrderNo(order.getOrderNo())).thenReturn(order,
                new MarketplaceOrderDO().setId(1L).setStatus("PAID").setPayOrderId(900L).setOrderNo(order.getOrderNo()).setPayAmount(5000L));
        when(payOrderApi.getOrder(900L)).thenReturn(payOrder(900L, order, 5000, PayOrderStatusEnum.SUCCESS.getStatus()));
        when(orderMapper.markPaid(eq(1L), eq(900L), any())).thenReturn(1);
        when(merchantOrderMapper.selectByPlatformOrderId(1L)).thenReturn(List.of(
                new MarketplaceMerchantOrderDO().setId(11L), new MarketplaceMerchantOrderDO().setId(12L)));
        when(merchantOrderMapper.markAllWaitShip(1L)).thenReturn(2);
        PayOrderNotifyReqDTO req = PayOrderNotifyReqDTO.builder().merchantOrderId(order.getOrderNo()).payOrderId(900L).build();

        service.updatePaid(req);
        service.updatePaid(req);

        verify(orderMapper, times(1)).markPaid(eq(1L), eq(900L), any());
        verify(merchantOrderMapper, times(1)).markAllWaitShip(1L);
        verifyNoInteractions(skuApi);
    }

    @Test void payAmountMismatchNeverMarksOrderPaid() {
        MarketplaceOrderDO order = waitingOrder(1L, 7L, 5000L).setPayOrderId(900L);
        when(orderMapper.selectByOrderNo(order.getOrderNo())).thenReturn(order);
        when(payOrderApi.getOrder(900L)).thenReturn(payOrder(900L, order, 4999, PayOrderStatusEnum.SUCCESS.getStatus()));
        assertThrows(RuntimeException.class, () -> service.updatePaid(PayOrderNotifyReqDTO.builder()
                .merchantOrderId(order.getOrderNo()).payOrderId(900L).build()));
        verify(orderMapper, never()).markPaid(anyLong(), anyLong(), any());
    }

    @Test void cancelledOrderCannotBecomePaid() {
        MarketplaceOrderDO order = waitingOrder(1L, 7L, 5000L).setStatus("CANCELLED").setPayOrderId(900L);
        when(orderMapper.selectByOrderNo(order.getOrderNo())).thenReturn(order, order);
        when(payOrderApi.getOrder(900L)).thenReturn(payOrder(900L, order, 5000, PayOrderStatusEnum.SUCCESS.getStatus()));
        when(orderMapper.markPaid(eq(1L), eq(900L), any())).thenReturn(0);
        assertThrows(RuntimeException.class, () -> service.updatePaid(PayOrderNotifyReqDTO.builder()
                .merchantOrderId(order.getOrderNo()).payOrderId(900L).build()));
    }

    @Test void paidOrderCannotUseOrdinaryCancel() {
        MarketplaceOrderDO order = waitingOrder(1L, 7L, 5000L).setStatus("PAID").setPayOrderId(900L);
        when(orderMapper.selectById(1L)).thenReturn(order);
        when(orderMapper.closeWaitPay(1L, "cancel")).thenReturn(0);
        assertThrows(RuntimeException.class, () -> service.cancel(7L,
                new AppMarketplaceOrderCancelReqVO().setId(1L).setReason("cancel")));
        verifyNoInteractions(skuApi);
    }

    @Test void expiredWaitPayClosesMerchantOrdersAndRestoresStockOnce() {
        MarketplaceOrderDO expired = waitingOrder(1L, 7L, 5000L);
        expired.setCreateTime(java.time.LocalDateTime.now().minusMinutes(31));
        when(orderMapper.selectExpiredWaitPay(any(), anyInt())).thenReturn(List.of(expired), List.of(expired));
        when(orderMapper.closeWaitPay(1L, "PAY_TIMEOUT")).thenReturn(1, 0);
        when(itemMapper.selectByPlatformOrderId(1L)).thenReturn(List.of(new MarketplaceOrderItemDO().setSkuId(21L).setCount(2)));
        when(merchantOrderMapper.selectByPlatformOrderId(1L)).thenReturn(List.of(new MarketplaceMerchantOrderDO().setId(11L)));
        when(merchantOrderMapper.cancelAllWaitPay(1L)).thenReturn(1);
        assertEquals(1, service.closeExpiredWaitPayOrders());
        assertEquals(0, service.closeExpiredWaitPayOrders());
        verify(skuApi, times(1)).updateSkuStock(any());
        verify(merchantOrderMapper, times(1)).cancelAllWaitPay(1L);
    }

    @Test void unexpiredAndPaidOrdersAreNotClosedByTimeout() {
        when(orderMapper.selectExpiredWaitPay(any(), anyInt())).thenReturn(List.of());
        assertEquals(0, service.closeExpiredWaitPayOrders());
        verify(orderMapper, never()).closeWaitPay(anyLong(), anyString());
        verifyNoInteractions(skuApi);
    }

    @Test void alreadyPaidOrderCannotRestoreStockWhenTimeoutRacesIt() {
        MarketplaceOrderDO expired = waitingOrder(1L, 7L, 5000L);
        when(orderMapper.selectExpiredWaitPay(any(), anyInt())).thenReturn(List.of(expired));
        when(orderMapper.closeWaitPay(1L, "PAY_TIMEOUT")).thenReturn(0);
        assertEquals(0, service.closeExpiredWaitPayOrders());
        verifyNoInteractions(skuApi);
        verify(merchantOrderMapper, never()).cancelAllWaitPay(anyLong());
    }

    @Test void paymentAndTimeoutUseMutuallyExclusiveWaitPayTransition() {
        MarketplaceOrderDO order = waitingOrder(1L, 7L, 5000L).setPayOrderId(900L);
        when(orderMapper.closeWaitPay(1L, "PAY_TIMEOUT")).thenReturn(1);
        when(itemMapper.selectByPlatformOrderId(1L)).thenReturn(List.of(new MarketplaceOrderItemDO().setSkuId(21L).setCount(1)));
        when(merchantOrderMapper.selectByPlatformOrderId(1L)).thenReturn(List.of(new MarketplaceMerchantOrderDO().setId(11L)));
        when(merchantOrderMapper.cancelAllWaitPay(1L)).thenReturn(1);
        assertEquals(true, ReflectionTestUtils.invokeMethod(service, "closeWaitPayOrder", order, "PAY_TIMEOUT"));
        when(orderMapper.markPaid(eq(1L), eq(900L), any())).thenReturn(0);
        when(orderMapper.selectByOrderNo(order.getOrderNo())).thenReturn(order);
        when(orderMapper.selectById(1L)).thenReturn(new MarketplaceOrderDO().setId(1L).setStatus("CANCELLED"));
        when(payOrderApi.getOrder(900L)).thenReturn(payOrder(900L, order, 5000, PayOrderStatusEnum.SUCCESS.getStatus()));
        assertThrows(RuntimeException.class, () -> service.updatePaid(PayOrderNotifyReqDTO.builder().merchantOrderId(order.getOrderNo()).payOrderId(900L).build()));
        verify(skuApi, times(1)).updateSkuStock(any());
    }

    @Test void shipOnlyMovesOnePaidMerchantOrder() {
        MarketplaceMerchantOrderDO merchantOrder = new MarketplaceMerchantOrderDO().setId(11L).setPlatformOrderId(1L).setStatus("WAIT_SHIP");
        when(merchantOrderMapper.selectById(11L)).thenReturn(merchantOrder);
        when(orderMapper.selectById(1L)).thenReturn(new MarketplaceOrderDO().setId(1L).setStatus("PAID"));
        when(merchantOrderMapper.ship(eq(11L), eq("EXPRESS"), eq("SF"), eq("顺丰"), eq("SF123"), any(), any())).thenReturn(1);
        MarketplaceMerchantOrderShipReqVO req = new MarketplaceMerchantOrderShipReqVO(); req.setShippingType("EXPRESS"); req.setLogisticsCompanyCode("SF"); req.setLogisticsCompanyName("顺丰"); req.setTrackingNo("SF123");
        service.ship(11L, req);
        verify(merchantOrderMapper).ship(eq(11L), eq("EXPRESS"), eq("SF"), eq("顺丰"), eq("SF123"), any(), any());
    }

    @Test void receiveRequiresOwnerAndCompletesPlatformOnlyAfterLastMerchantOrder() {
        MarketplaceMerchantOrderDO merchantOrder = new MarketplaceMerchantOrderDO().setId(11L).setPlatformOrderId(1L).setStatus("SHIPPED");
        when(merchantOrderMapper.selectById(11L)).thenReturn(merchantOrder);
        when(orderMapper.selectById(1L)).thenReturn(new MarketplaceOrderDO().setId(1L).setMemberId(7L).setStatus("PAID"));
        when(merchantOrderMapper.receive(eq(11L), any())).thenReturn(1);
        when(merchantOrderMapper.countNotCompletedByPlatformOrderId(1L)).thenReturn(0L);
        AppMarketplaceMerchantOrderReceiveReqVO req = new AppMarketplaceMerchantOrderReceiveReqVO(); req.setMerchantOrderId(11L);
        service.receive(7L, req);
        verify(orderMapper).markCompleted(eq(1L), any());
        assertThrows(RuntimeException.class, () -> service.receive(8L, req));
    }

    private void mockTwoMerchantContext() {
        when(cartApi.getCartItems(eq(7L),anyCollection())).thenReturn(List.of(cart(11,31,21,2),cart(12,32,22,1)));
        when(addressApi.getAddress(88L,7L)).thenReturn(new MemberAddressRespDTO().setId(88L).setUserId(7L).setName("测试收件人").setMobile("13800000000").setAreaId(320200).setDetailAddress("虚构开发测试地址"));
        ProductSkuRespDTO a=sku(21,31,500),b=sku(22,32,4000); when(skuApi.getSkuMap(anyCollection())).thenReturn(Map.of(21L,a,22L,b));
        ProductSpuRespDTO sa=spu(31,"测试商品A"),sb=spu(32,"测试商品B"); when(spuApi.getSpuList(anyCollection())).thenReturn(List.of(sa,sb));
        when(relationMapper.selectListBySpuIds(anyCollection())).thenReturn(List.of(rel(31,1,1),rel(32,2,2)));
        when(merchantMapper.selectByIds(anyCollection())).thenReturn(List.of(merchant(1,"商户A"),merchant(2,"商户B")));
        when(shopMapper.selectByIds(anyCollection())).thenReturn(List.of(shop(1,1,"店铺A"),shop(2,2,"店铺B")));
    }
    private void mockSingleMerchantContext() {
        when(cartApi.getCartItems(eq(7L),anyCollection())).thenReturn(List.of(cart(11,31,21,2)));
        when(addressApi.getAddress(88L,7L)).thenReturn(new MemberAddressRespDTO().setId(88L).setUserId(7L).setName("测试收件人").setMobile("13800000000").setAreaId(320200).setDetailAddress("虚构开发测试地址"));
        ProductSkuRespDTO a=sku(21,31,500); when(skuApi.getSkuMap(anyCollection())).thenReturn(Map.of(21L,a));
        when(spuApi.getSpuList(anyCollection())).thenReturn(List.of(spu(31,"测试商品A")));
        when(relationMapper.selectListBySpuIds(anyCollection())).thenReturn(List.of(rel(31,1,1)));
        when(merchantMapper.selectByIds(anyCollection())).thenReturn(List.of(merchant(1,"商户A")));
        when(shopMapper.selectByIds(anyCollection())).thenReturn(List.of(shop(1,1,"店铺A")));
    }
    private AppMarketplaceOrderReqVO req(List<Long> ids,String key){return new AppMarketplaceOrderReqVO().setCartItemIds(ids).setAddressId(88L).setRequestId(key);}
    private String hash(AppMarketplaceOrderReqVO r){return cn.hutool.crypto.digest.DigestUtil.sha256Hex(r.getCartItemIds().stream().distinct().sorted().map(String::valueOf).collect(java.util.stream.Collectors.joining(","))+"|"+r.getAddressId()+"|");}
    private CartItemRespDTO cart(long id,long spu,long sku,int count){return new CartItemRespDTO().setId(id).setMemberId(7L).setSpuId(spu).setSkuId(sku).setCount(count).setSelected(true);}
    private ProductSkuRespDTO sku(long id,long spu,int price){return new ProductSkuRespDTO().setId(id).setSpuId(spu).setPrice(price).setStock(10).setProperties(List.of());}
    private ProductSpuRespDTO spu(long id,String name){return new ProductSpuRespDTO().setId(id).setName(name).setPicUrl("test.png").setStatus(ProductSpuStatusEnum.ENABLE.getStatus());}
    private MarketplaceProductRelationDO rel(long spu,long merchant,long shop){return new MarketplaceProductRelationDO().setSpuId(spu).setMerchantId(merchant).setShopId(shop).setStatus(CommonStatusEnum.ENABLE.getStatus());}
    private MarketplaceMerchantDO merchant(long id,String name){return new MarketplaceMerchantDO().setId(id).setName(name).setStatus(CommonStatusEnum.ENABLE.getStatus());}
    private MarketplaceShopDO shop(long id,long merchant,String name){return new MarketplaceShopDO().setId(id).setMerchantId(merchant).setName(name).setStatus(CommonStatusEnum.ENABLE.getStatus());}
    private MarketplaceOrderDO waitingOrder(long id,long member,long amount){return new MarketplaceOrderDO().setId(id).setMemberId(member).setOrderNo("PO-"+id).setStatus("WAIT_PAY").setPayAmount(amount);}
    private PayOrderRespDTO payOrder(long id,MarketplaceOrderDO order,int price,int status){return new PayOrderRespDTO().setId(id).setMerchantOrderId(order.getOrderNo()).setPrice(price).setStatus(status).setSuccessTime(java.time.LocalDateTime.now());}
}
