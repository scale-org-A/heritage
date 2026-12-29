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
import cn.iocoder.yudao.module.marketplace.dal.dataobject.order.MarketplaceOrderItemDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MarketplaceOrderItemMapper
extends BaseMapperX<MarketplaceOrderItemDO> {
    default public List<MarketplaceOrderItemDO> selectByPlatformOrderId(Long platformOrderId) {
        return this.selectList(MarketplaceOrderItemDO::getPlatformOrderId, platformOrderId);
    }

    default public MarketplaceOrderItemDO selectByIdAndMerchantOrderId(Long id, Long merchantOrderId) {
        return this.selectOne(new LambdaQueryWrapperX<MarketplaceOrderItemDO>()
                .eq(MarketplaceOrderItemDO::getId, id)
                .eq(MarketplaceOrderItemDO::getMerchantOrderId, merchantOrderId));
    }

    default public int addRefunded(Long id, Integer refundedCount, Long refundAmount) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceOrderItemDO>()
                .eq(MarketplaceOrderItemDO::getId, id)
                .setSql("refunded_count = refunded_count + " + refundedCount)
                .setSql("refund_amount = refund_amount + " + refundAmount)
                .set(MarketplaceOrderItemDO::getRefundStatus, "REFUNDED"));
    }
}
