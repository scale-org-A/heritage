package cn.iocoder.yudao.module.marketplace.service.order;

import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.digest.DigestUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.marketplace.controller.app.order.vo.*;
import cn.iocoder.yudao.module.marketplace.controller.admin.order.vo.MarketplaceMerchantOrderShipReqVO;
import cn.iocoder.yudao.module.marketplace.config.MarketplaceOrderProperties;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.*;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.order.*;
import cn.iocoder.yudao.module.marketplace.dal.mysql.*;
import cn.iocoder.yudao.module.marketplace.dal.mysql.order.*;
import cn.iocoder.yudao.module.member.api.address.MemberAddressApi;
import cn.iocoder.yudao.module.member.api.address.dto.MemberAddressRespDTO;
import cn.iocoder.yudao.module.product.api.property.dto.ProductPropertyValueDetailRespDTO;
import cn.iocoder.yudao.module.product.api.sku.ProductSkuApi;
import cn.iocoder.yudao.module.product.api.sku.dto.*;
import cn.iocoder.yudao.module.product.api.spu.ProductSpuApi;
import cn.iocoder.yudao.module.product.api.spu.dto.ProductSpuRespDTO;
import cn.iocoder.yudao.module.product.enums.spu.ProductSpuStatusEnum;
import cn.iocoder.yudao.module.trade.api.cart.CartApi;
import cn.iocoder.yudao.module.trade.api.cart.dto.CartItemRespDTO;
import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.module.pay.api.notify.dto.PayOrderNotifyReqDTO;
import cn.iocoder.yudao.module.pay.api.order.PayOrderApi;
import cn.iocoder.yudao.module.pay.api.order.dto.PayOrderCreateReqDTO;
import cn.iocoder.yudao.module.pay.api.order.dto.PayOrderRespDTO;
import cn.iocoder.yudao.module.pay.enums.order.PayOrderStatusEnum;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.marketplace.enums.ErrorCodeConstants.*;

@Service
@Slf4j
public class MarketplaceOrderServiceImpl implements MarketplaceOrderService {
    @Resource private CartApi cartApi;
    @Resource private ProductSkuApi skuApi;
    @Resource private ProductSpuApi spuApi;
    @Resource private MemberAddressApi addressApi;
    @Resource private MarketplaceProductRelationMapper relationMapper;
    @Resource private MarketplaceMerchantMapper merchantMapper;
    @Resource private MarketplaceShopMapper shopMapper;
    @Resource private MarketplaceOrderMapper orderMapper;
    @Resource private MarketplaceMerchantOrderMapper merchantOrderMapper;
    @Resource private MarketplaceOrderItemMapper itemMapper;
    @Resource private PayOrderApi payOrderApi;
    @Resource private MarketplaceOrderProperties orderProperties;
    @Value("${marketplace.pay.app-key:heritage-marketplace}") private String payAppKey;

    @Override
    public AppMarketplaceOrderRespVO preview(Long memberId, AppMarketplaceOrderReqVO req) {
        Prepared prepared = prepare(memberId, req);
        return toPreview(prepared);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(Long memberId, AppMarketplaceOrderReqVO req) {
        if (req.getRequestId() == null || req.getRequestId().isBlank()) throw exception(ORDER_REQUEST_ID_REQUIRED);
        String requestHash = requestHash(req);
        MarketplaceOrderDO existing = orderMapper.selectByMemberAndRequestKey(memberId, req.getRequestId());
        if (existing != null) {
            if (!Objects.equals(existing.getRequestHash(), requestHash)) throw exception(ORDER_IDEMPOTENCY_CONFLICT);
            return existing.getId();
        }
        Prepared p = prepare(memberId, req); // Create must recalculate independently of Preview.

        MarketplaceOrderDO order = new MarketplaceOrderDO().setOrderNo(number("PO"))
                .setMemberId(memberId).setOrderType("PRODUCT").setStatus("WAIT_PAY")
                .setTotalAmount(p.total).setDiscountAmount(0L).setDeliveryAmount(0L).setPayAmount(p.total)
                .setReceiverName(p.address.getName()).setReceiverMobile(p.address.getMobile())
                .setReceiverAreaId(p.address.getAreaId()).setReceiverDetailAddress(p.address.getDetailAddress())
                .setUserRemark(req.getUserRemark()).setRequestKey(req.getRequestId()).setRequestHash(requestHash).setVersion(0);
        orderMapper.insert(order);

        Map<Long, MarketplaceMerchantOrderDO> groups = new LinkedHashMap<>();
        for (PreparedItem item : p.items) {
            MarketplaceMerchantOrderDO mo = groups.computeIfAbsent(item.relation.getMerchantId(), key -> {
                MarketplaceMerchantDO merchant = p.merchants.get(key);
                MarketplaceShopDO shop = p.shops.get(item.relation.getShopId());
                MarketplaceMerchantOrderDO bean = new MarketplaceMerchantOrderDO().setMerchantOrderNo(number("MO"))
                        .setPlatformOrderId(order.getId()).setMerchantId(key).setShopId(shop.getId()).setStatus("WAIT_PAY")
                        .setGoodsAmount(0L).setDiscountAmount(0L).setDeliveryAmount(0L).setPayAmount(0L).setRefundAmount(0L)
                        .setMerchantNameSnapshot(merchant.getName()).setShopNameSnapshot(shop.getName()).setVersion(0);
                merchantOrderMapper.insert(bean); return bean;
            });
            mo.setGoodsAmount(add(mo.getGoodsAmount(), item.amount)).setPayAmount(add(mo.getPayAmount(), item.amount));
            merchantOrderMapper.updateById(mo);
            itemMapper.insert(new MarketplaceOrderItemDO().setPlatformOrderId(order.getId()).setMerchantOrderId(mo.getId())
                    .setSpuId(item.sku.getSpuId()).setSkuId(item.sku.getId()).setProductName(item.spu.getName())
                    .setSkuProperties(properties(item.sku)).setPicUrl(item.sku.getPicUrl() == null ? item.spu.getPicUrl() : item.sku.getPicUrl())
                    .setPrice((long) item.sku.getPrice()).setCount(item.cart.getCount()).setTotalAmount(item.amount)
                    .setMerchantId(item.relation.getMerchantId()).setShopId(item.relation.getShopId())
                    .setRefundStatus("NONE").setRefundAmount(0L));
        }
        skuApi.updateSkuStock(new ProductSkuUpdateStockReqDTO(p.items.stream().map(i -> {
            ProductSkuUpdateStockReqDTO.Item stock = new ProductSkuUpdateStockReqDTO.Item();
            stock.setId(i.sku.getId()); stock.setIncrCount(-i.cart.getCount()); return stock;
        }).toList()));
        cartApi.deleteCartItems(memberId, req.getCartItemIds());
        return order.getId();
    }

    @Override public AppMarketplaceOrderRespVO get(Long memberId, Long id) { return assemble(requireOrder(id, memberId)); }
    @Override public PageResult<AppMarketplaceOrderRespVO> page(Long memberId, PageParam req) { return mapPage(orderMapper.selectPage(req, memberId)); }
    @Override public AppMarketplaceOrderRespVO adminGet(Long id) { return assemble(requireOrder(id, null)); }
    @Override public PageResult<AppMarketplaceOrderRespVO> adminPage(Long memberId, PageParam req) { return mapPage(orderMapper.selectPage(req, memberId)); }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancel(Long memberId, AppMarketplaceOrderCancelReqVO req) {
        MarketplaceOrderDO order = requireOrder(req.getId(), memberId);
        if ("CANCELLED".equals(order.getStatus())) return;
        if (!closeWaitPayOrder(order, req.getReason())) throw exception(ORDER_STATUS_INVALID);
    }

    @Override @Transactional(rollbackFor = Exception.class)
    public int closeExpiredWaitPayOrders() {
        int count = 0;
        LocalDateTime cutoff = LocalDateTime.now().minusMinutes(orderProperties.getPayTimeoutMinutes());
        for (MarketplaceOrderDO order : orderMapper.selectExpiredWaitPay(cutoff, orderProperties.getTimeoutBatchSize())) {
            if (closeWaitPayOrder(order, "PAY_TIMEOUT")) count++;
        }
        return count;
    }

    /** The conditional WAIT_PAY update is the single race boundary shared with payment success. */
    private boolean closeWaitPayOrder(MarketplaceOrderDO order, String reason) {
        if (orderMapper.closeWaitPay(order.getId(), reason) != 1) return false;
        List<MarketplaceOrderItemDO> items = itemMapper.selectByPlatformOrderId(order.getId());
        skuApi.updateSkuStock(new ProductSkuUpdateStockReqDTO(items.stream().map(i -> {
            ProductSkuUpdateStockReqDTO.Item stock = new ProductSkuUpdateStockReqDTO.Item();
            stock.setId(i.getSkuId()); stock.setIncrCount(i.getCount()); return stock;
        }).toList()));
        List<MarketplaceMerchantOrderDO> merchantOrders = merchantOrderMapper.selectByPlatformOrderId(order.getId());
        if (merchantOrders.isEmpty() || merchantOrderMapper.cancelAllWaitPay(order.getId()) != merchantOrders.size()) throw exception(ORDER_STATUS_INVALID);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AppMarketplaceOrderPayRespVO preparePayment(Long memberId, Long orderId, String userIp) {
        MarketplaceOrderDO order = requireOrder(orderId, memberId);
        if (!"WAIT_PAY".equals(order.getStatus())) throw exception(ORDER_STATUS_INVALID);
        int payPrice = toPayPrice(order.getPayAmount());
        Long payOrderId = payOrderApi.createOrder(new PayOrderCreateReqDTO()
                .setAppKey(payAppKey).setUserIp(userIp).setUserId(memberId).setUserType(UserTypeEnum.MEMBER.getValue())
                .setMerchantOrderId(order.getOrderNo()).setSubject(paymentSubject(order))
                .setBody("非遗平台商品订单").setPrice(payPrice).setExpireTime(LocalDateTime.now().plusMinutes(orderProperties.getPayTimeoutMinutes())));
        PayOrderRespDTO payOrder = payOrderApi.getOrder(payOrderId);
        validatePayReference(order, payOrderId, payOrder);
        if (orderMapper.bindPayOrder(order.getId(), memberId, payOrderId) != 1) {
            MarketplaceOrderDO latest = requireOrder(order.getId(), memberId);
            if (!"WAIT_PAY".equals(latest.getStatus()) || !Objects.equals(latest.getPayOrderId(), payOrderId)) {
                throw exception(ORDER_STATUS_INVALID);
            }
        }
        return new AppMarketplaceOrderPayRespVO().setOrderId(order.getId()).setPayOrderId(payOrderId)
                .setPayAmount(order.getPayAmount()).setPayStatus(payOrder.getStatus());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePaid(PayOrderNotifyReqDTO req) {
        MarketplaceOrderDO order = orderMapper.selectByOrderNo(req.getMerchantOrderId());
        if (order == null) throw exception(ORDER_NOT_EXISTS);
        PayOrderRespDTO payOrder = payOrderApi.getOrder(req.getPayOrderId());
        validatePayReference(order, req.getPayOrderId(), payOrder);
        if (!PayOrderStatusEnum.isSuccess(payOrder.getStatus())) throw exception(ORDER_PAY_NOT_SUCCESS);
        if ("PAID".equals(order.getStatus()) && Objects.equals(order.getPayOrderId(), req.getPayOrderId())) return;
        if (orderMapper.markPaid(order.getId(), req.getPayOrderId(), payOrder.getSuccessTime()) != 1) {
            MarketplaceOrderDO latest = orderMapper.selectById(order.getId());
            if (latest != null && "PAID".equals(latest.getStatus()) && Objects.equals(latest.getPayOrderId(), req.getPayOrderId())) return;
            throw exception(ORDER_STATUS_INVALID);
        }
        List<MarketplaceMerchantOrderDO> merchantOrders = merchantOrderMapper.selectByPlatformOrderId(order.getId());
        if (merchantOrders.isEmpty() || merchantOrderMapper.markAllWaitShip(order.getId()) != merchantOrders.size()) {
            throw exception(ORDER_STATUS_INVALID);
        }
    }

    @Override @Transactional(rollbackFor = Exception.class)
    public void ship(Long merchantOrderId, MarketplaceMerchantOrderShipReqVO req) {
        MarketplaceMerchantOrderDO merchantOrder = requireMerchantOrder(merchantOrderId);
        MarketplaceOrderDO platformOrder = requireOrder(merchantOrder.getPlatformOrderId(), null);
        if (!"PAID".equals(platformOrder.getStatus()) || !"WAIT_SHIP".equals(merchantOrder.getStatus())) throw exception(ORDER_STATUS_INVALID);
        String type = req.getShippingType().trim().toUpperCase(Locale.ROOT);
        String code = null, name = null, trackingNo = null;
        if ("EXPRESS".equals(type)) {
            code = requireText(req.getLogisticsCompanyCode());
            name = requireText(req.getLogisticsCompanyName());
            trackingNo = requireText(req.getTrackingNo());
        } else if (!"NO_EXPRESS".equals(type)) {
            throw exception(ORDER_SHIPPING_TYPE_INVALID);
        }
        if (merchantOrderMapper.ship(merchantOrderId, type, code, name, trackingNo, trimToNull(req.getDeliveryRemark()), LocalDateTime.now()) != 1) {
            throw exception(ORDER_STATUS_INVALID);
        }
    }

    @Override @Transactional(rollbackFor = Exception.class)
    public void receive(Long memberId, AppMarketplaceMerchantOrderReceiveReqVO req) {
        MarketplaceMerchantOrderDO merchantOrder = requireMerchantOrder(req.getMerchantOrderId());
        MarketplaceOrderDO platformOrder = requireOrder(merchantOrder.getPlatformOrderId(), memberId);
        if (!"PAID".equals(platformOrder.getStatus()) || !"SHIPPED".equals(merchantOrder.getStatus())) throw exception(ORDER_STATUS_INVALID);
        LocalDateTime now = LocalDateTime.now();
        if (merchantOrderMapper.receive(merchantOrder.getId(), now) != 1) throw exception(ORDER_STATUS_INVALID);
        if (merchantOrderMapper.countNotCompletedByPlatformOrderId(platformOrder.getId()) == 0) orderMapper.markCompleted(platformOrder.getId(), now);
    }

    private void validatePayReference(MarketplaceOrderDO order, Long payOrderId, PayOrderRespDTO payOrder) {
        if (payOrder == null || !Objects.equals(payOrder.getId(), payOrderId)
                || !Objects.equals(payOrder.getMerchantOrderId(), order.getOrderNo())
                || order.getPayOrderId() != null && !Objects.equals(order.getPayOrderId(), payOrderId)) {
            throw exception(ORDER_PAY_REFERENCE_INVALID);
        }
        if (!Objects.equals(payOrder.getPrice(), toPayPrice(order.getPayAmount()))) {
            log.error("[validatePayReference][PAY_AMOUNT_MISMATCH orderId={} payOrderId={} orderAmount={} paidAmount={}]",
                    order.getId(), payOrderId, order.getPayAmount(), payOrder.getPrice());
            throw exception(ORDER_PAY_AMOUNT_MISMATCH);
        }
    }

    private int toPayPrice(Long amount) {
        if (amount == null || amount <= 0 || amount > Integer.MAX_VALUE) throw exception(ORDER_PAY_AMOUNT_INVALID);
        return amount.intValue();
    }

    private String paymentSubject(MarketplaceOrderDO order) {
        String subject = "非遗平台订单-" + order.getOrderNo();
        return subject.length() <= PayOrderCreateReqDTO.SUBJECT_MAX_LENGTH ? subject
                : subject.substring(0, PayOrderCreateReqDTO.SUBJECT_MAX_LENGTH);
    }

    private Prepared prepare(Long memberId, AppMarketplaceOrderReqVO req) {
        List<CartItemRespDTO> carts = cartApi.getCartItems(memberId, req.getCartItemIds());
        if (carts.size() != new HashSet<>(req.getCartItemIds()).size() || carts.stream().anyMatch(c -> !Boolean.TRUE.equals(c.getSelected()) || c.getCount() == null || c.getCount() <= 0)) throw exception(ORDER_CART_INVALID);
        MemberAddressRespDTO address = addressApi.getAddress(req.getAddressId(), memberId);
        Map<Long, ProductSkuRespDTO> skus = skuApi.getSkuMap(carts.stream().map(CartItemRespDTO::getSkuId).toList());
        Map<Long, ProductSpuRespDTO> spus = spuApi.getSpuList(skus.values().stream().map(ProductSkuRespDTO::getSpuId).toList()).stream().collect(Collectors.toMap(ProductSpuRespDTO::getId, Function.identity()));
        List<MarketplaceProductRelationDO> relations = relationMapper.selectListBySpuIds(spus.keySet());
        Map<Long, List<MarketplaceProductRelationDO>> bySpu = relations.stream().filter(r -> CommonStatusEnum.isEnable(r.getStatus())).collect(Collectors.groupingBy(MarketplaceProductRelationDO::getSpuId));
        Map<Long, MarketplaceMerchantDO> merchants = merchantMapper.selectByIds(relations.stream().map(MarketplaceProductRelationDO::getMerchantId).collect(Collectors.toSet())).stream().collect(Collectors.toMap(MarketplaceMerchantDO::getId, Function.identity()));
        Map<Long, MarketplaceShopDO> shops = shopMapper.selectByIds(relations.stream().map(MarketplaceProductRelationDO::getShopId).collect(Collectors.toSet())).stream().collect(Collectors.toMap(MarketplaceShopDO::getId, Function.identity()));
        long total = 0; List<PreparedItem> items = new ArrayList<>();
        for (CartItemRespDTO cart : carts) {
            ProductSkuRespDTO sku = skus.get(cart.getSkuId());
            ProductSpuRespDTO spu = sku == null ? null : spus.get(sku.getSpuId());
            if (sku == null || spu == null || !Objects.equals(cart.getSpuId(), sku.getSpuId()) || !ProductSpuStatusEnum.isEnable(spu.getStatus())) throw exception(PRODUCT_NOT_SALEABLE);
            List<MarketplaceProductRelationDO> matches = bySpu.getOrDefault(spu.getId(), List.of());
            if (matches.size() != 1) throw exception(ORDER_PRODUCT_RELATION_INVALID);
            MarketplaceProductRelationDO relation = matches.get(0); MarketplaceMerchantDO merchant = merchants.get(relation.getMerchantId()); MarketplaceShopDO shop = shops.get(relation.getShopId());
            if (merchant == null || shop == null || !CommonStatusEnum.isEnable(merchant.getStatus()) || !CommonStatusEnum.isEnable(shop.getStatus()) || !Objects.equals(shop.getMerchantId(), merchant.getId())) throw exception(ORDER_PRODUCT_RELATION_INVALID);
            long amount = multiply(sku.getPrice(), cart.getCount()); total = add(total, amount); items.add(new PreparedItem(cart, sku, spu, relation, amount));
        }
        return new Prepared(address, items, merchants, shops, total);
    }

    private AppMarketplaceOrderRespVO toPreview(Prepared p) {
        AppMarketplaceOrderRespVO out = new AppMarketplaceOrderRespVO().setOrderType("PRODUCT").setStatus("PREVIEW").setGoodsAmount(p.total).setDiscountAmount(0L).setDeliveryAmount(0L).setPayAmount(p.total)
                .setReceiverName(p.address.getName()).setReceiverMobile(p.address.getMobile()).setReceiverAreaId(p.address.getAreaId()).setReceiverDetailAddress(p.address.getDetailAddress());
        out.setMerchantOrders(p.items.stream().collect(Collectors.groupingBy(i -> i.relation.getMerchantId(), LinkedHashMap::new, Collectors.toList())).entrySet().stream().map(e -> {
            List<PreparedItem> list=e.getValue(); MarketplaceProductRelationDO rel=list.get(0).relation; AppMarketplaceOrderRespVO.MerchantGroup g=new AppMarketplaceOrderRespVO.MerchantGroup();
            g.setMerchantId(e.getKey()); g.setShopId(rel.getShopId()); g.setMerchantName(p.merchants.get(e.getKey()).getName()); g.setShopName(p.shops.get(rel.getShopId()).getName()); g.setStatus("PREVIEW");
            g.setGoodsAmount(list.stream().mapToLong(i -> i.amount).sum()); g.setPayAmount(g.getGoodsAmount()); g.setItems(list.stream().map(this::item).toList()); return g;
        }).toList()); return out;
    }
    private AppMarketplaceOrderRespVO.Item item(PreparedItem i) { AppMarketplaceOrderRespVO.Item v=new AppMarketplaceOrderRespVO.Item(); v.setSpuId(i.sku.getSpuId()); v.setSkuId(i.sku.getId()); v.setProductName(i.spu.getName()); v.setSkuProperties(properties(i.sku)); v.setPicUrl(i.sku.getPicUrl()==null?i.spu.getPicUrl():i.sku.getPicUrl()); v.setPrice((long)i.sku.getPrice()); v.setCount(i.cart.getCount()); v.setTotalAmount(i.amount); return v; }
    private MarketplaceOrderDO requireOrder(Long id, Long memberId) { MarketplaceOrderDO o=orderMapper.selectById(id); if(o==null || memberId!=null&&!Objects.equals(memberId,o.getMemberId())) throw exception(ORDER_NOT_EXISTS); return o; }
    private MarketplaceMerchantOrderDO requireMerchantOrder(Long id) { MarketplaceMerchantOrderDO order = merchantOrderMapper.selectById(id); if (order == null) throw exception(MERCHANT_ORDER_NOT_EXISTS); return order; }
    private String requireText(String value) { String text = trimToNull(value); if (text == null) throw exception(ORDER_EXPRESS_INFORMATION_REQUIRED); return text; }
    private String trimToNull(String value) { if (value == null) return null; String text = value.trim(); return text.isEmpty() ? null : text; }
    private AppMarketplaceOrderRespVO assemble(MarketplaceOrderDO o) { AppMarketplaceOrderRespVO r=new AppMarketplaceOrderRespVO().setId(o.getId()).setOrderNo(o.getOrderNo()).setOrderType(o.getOrderType()).setStatus(o.getStatus()).setGoodsAmount(o.getTotalAmount()).setDiscountAmount(o.getDiscountAmount()).setDeliveryAmount(o.getDeliveryAmount()).setPayAmount(o.getPayAmount()).setPayOrderId(o.getPayOrderId()).setPayTime(o.getPayTime()).setReceiverName(o.getReceiverName()).setReceiverMobile(o.getReceiverMobile()).setReceiverAreaId(o.getReceiverAreaId()).setReceiverDetailAddress(o.getReceiverDetailAddress()).setCreateTime(o.getCreateTime());
        Map<Long,List<MarketplaceOrderItemDO>> byMo=itemMapper.selectByPlatformOrderId(o.getId()).stream().collect(Collectors.groupingBy(MarketplaceOrderItemDO::getMerchantOrderId)); r.setMerchantOrders(merchantOrderMapper.selectByPlatformOrderId(o.getId()).stream().map(m->{ AppMarketplaceOrderRespVO.MerchantGroup g=new AppMarketplaceOrderRespVO.MerchantGroup().setId(m.getId()).setMerchantId(m.getMerchantId()).setShopId(m.getShopId()).setMerchantName(m.getMerchantNameSnapshot()).setShopName(m.getShopNameSnapshot()).setGoodsAmount(m.getGoodsAmount()).setPayAmount(m.getPayAmount()).setStatus(m.getStatus()).setShippingType(m.getShippingType()).setLogisticsCompanyCode(m.getLogisticsCompanyCode()).setLogisticsCompanyName(m.getLogisticsCompanyName()).setTrackingNo(m.getTrackingNo()).setDeliveryRemark(m.getDeliveryRemark()).setShipTime(m.getShipTime()).setReceiveTime(m.getReceiveTime()).setFinishTime(m.getFinishTime()); g.setItems(byMo.getOrDefault(m.getId(),List.of()).stream().map(i->new AppMarketplaceOrderRespVO.Item().setId(i.getId()).setSpuId(i.getSpuId()).setSkuId(i.getSkuId()).setProductName(i.getProductName()).setSkuProperties(i.getSkuProperties()).setPicUrl(i.getPicUrl()).setPrice(i.getPrice()).setCount(i.getCount()).setTotalAmount(i.getTotalAmount())).toList()); return g; }).toList()); return r; }
    private PageResult<AppMarketplaceOrderRespVO> mapPage(PageResult<MarketplaceOrderDO> p) { return new PageResult<>(p.getList().stream().map(this::assemble).toList(), p.getTotal()); }
    private String properties(ProductSkuRespDTO sku) { return sku.getProperties()==null?"":sku.getProperties().stream().map(ProductPropertyValueDetailRespDTO::getValueName).collect(Collectors.joining(" / ")); }
    private String number(String prefix) { return prefix + IdUtil.fastSimpleUUID().toUpperCase(Locale.ROOT); }
    private String requestHash(AppMarketplaceOrderReqVO req) { return DigestUtil.sha256Hex(req.getCartItemIds().stream().distinct().sorted().map(String::valueOf).collect(Collectors.joining(",")) + "|" + req.getAddressId() + "|" + Objects.toString(req.getUserRemark(), "")); }
    private long multiply(int price,int count){ try{return Math.multiplyExact((long)price,(long)count);}catch(ArithmeticException e){throw exception(ORDER_AMOUNT_OVERFLOW);} }
    private long add(long a,long b){ try{return Math.addExact(a,b);}catch(ArithmeticException e){throw exception(ORDER_AMOUNT_OVERFLOW);} }
    private record Prepared(MemberAddressRespDTO address,List<PreparedItem> items,Map<Long,MarketplaceMerchantDO> merchants,Map<Long,MarketplaceShopDO> shops,long total) {}
    private record PreparedItem(CartItemRespDTO cart,ProductSkuRespDTO sku,ProductSpuRespDTO spu,MarketplaceProductRelationDO relation,long amount) {}
}
