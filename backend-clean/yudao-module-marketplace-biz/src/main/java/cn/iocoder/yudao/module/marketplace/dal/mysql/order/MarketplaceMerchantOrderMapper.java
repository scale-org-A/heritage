/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX
 *  cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX
 *  com.baomidou.mybatisplus.core.conditions.Wrapper
 *  com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper
 *  org.apache.ibatis.annotations.Mapper
 */
package cn.iocoder.yudao.module.marketplace.dal.mysql.order;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.order.MarketplaceMerchantOrderDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import java.time.LocalDateTime;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MarketplaceMerchantOrderMapper
extends BaseMapperX<MarketplaceMerchantOrderDO> {
    default public List<MarketplaceMerchantOrderDO> selectByPlatformOrderId(Long platformOrderId) {
        return this.selectList(MarketplaceMerchantOrderDO::getPlatformOrderId, platformOrderId);
    }

    default public int markAllWaitShip(Long platformOrderId) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceMerchantOrderDO>()
                .eq(MarketplaceMerchantOrderDO::getPlatformOrderId, platformOrderId)
                .eq(MarketplaceMerchantOrderDO::getStatus, "WAIT_PAY")
                .set(MarketplaceMerchantOrderDO::getStatus, "WAIT_SHIP"));
    }

    default public int cancelAllWaitPay(Long platformOrderId) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceMerchantOrderDO>()
                .eq(MarketplaceMerchantOrderDO::getPlatformOrderId, platformOrderId)
                .eq(MarketplaceMerchantOrderDO::getStatus, "WAIT_PAY")
                .set(MarketplaceMerchantOrderDO::getStatus, "CANCELLED"));
    }

    default public int ship(Long id, String shippingType, String logisticsCompanyCode, String logisticsCompanyName,
                            String trackingNo, String deliveryRemark, LocalDateTime shipTime) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceMerchantOrderDO>()
                .eq(MarketplaceMerchantOrderDO::getId, id)
                .eq(MarketplaceMerchantOrderDO::getStatus, "WAIT_SHIP")
                .set(MarketplaceMerchantOrderDO::getStatus, "SHIPPED")
                .set(MarketplaceMerchantOrderDO::getShippingType, shippingType)
                .set(MarketplaceMerchantOrderDO::getLogisticsCompanyCode, logisticsCompanyCode)
                .set(MarketplaceMerchantOrderDO::getLogisticsCompanyName, logisticsCompanyName)
                .set(MarketplaceMerchantOrderDO::getTrackingNo, trackingNo)
                .set(MarketplaceMerchantOrderDO::getDeliveryRemark, deliveryRemark)
                .set(MarketplaceMerchantOrderDO::getShipTime, shipTime));
    }

    default public int receive(Long id, LocalDateTime receiveTime) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceMerchantOrderDO>()
                .eq(MarketplaceMerchantOrderDO::getId, id)
                .eq(MarketplaceMerchantOrderDO::getStatus, "SHIPPED")
                .set(MarketplaceMerchantOrderDO::getStatus, "COMPLETED")
                .set(MarketplaceMerchantOrderDO::getReceiveTime, receiveTime)
                .set(MarketplaceMerchantOrderDO::getFinishTime, receiveTime));
    }

    default public long countNotCompletedByPlatformOrderId(Long platformOrderId) {
        return this.selectCount(new LambdaQueryWrapperX<MarketplaceMerchantOrderDO>()
                .eq(MarketplaceMerchantOrderDO::getPlatformOrderId, platformOrderId)
                .ne(MarketplaceMerchantOrderDO::getStatus, "COMPLETED"));
    }
}
