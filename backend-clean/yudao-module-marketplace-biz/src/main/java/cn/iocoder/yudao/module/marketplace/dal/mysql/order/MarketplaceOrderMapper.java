/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cn.iocoder.yudao.framework.common.pojo.PageParam
 *  cn.iocoder.yudao.framework.common.pojo.PageResult
 *  cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO
 *  cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX
 *  cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX
 *  com.baomidou.mybatisplus.core.conditions.Wrapper
 *  com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper
 *  com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper
 *  org.apache.ibatis.annotations.Mapper
 */
package cn.iocoder.yudao.module.marketplace.dal.mysql.order;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.order.MarketplaceOrderDO;
import cn.iocoder.yudao.module.marketplace.controller.admin.order.vo.MarketplaceOrderPageReqVO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import java.time.LocalDateTime;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MarketplaceOrderMapper
extends BaseMapperX<MarketplaceOrderDO> {
    default public MarketplaceOrderDO selectByMemberAndRequestKey(Long memberId, String requestKey) {
        return this.selectOne(new LambdaQueryWrapperX<MarketplaceOrderDO>()
                .eq(MarketplaceOrderDO::getMemberId, memberId)
                .eq(MarketplaceOrderDO::getRequestKey, requestKey));
    }

    default public MarketplaceOrderDO selectByOrderNo(String orderNo) {
        return this.selectOne(MarketplaceOrderDO::getOrderNo, orderNo);
    }

    default public PageResult<MarketplaceOrderDO> selectPage(PageParam pageParam, Long memberId) {
        return this.selectPage(pageParam, new LambdaQueryWrapperX<MarketplaceOrderDO>()
                .eqIfPresent(MarketplaceOrderDO::getMemberId, memberId)
                .orderByDesc(MarketplaceOrderDO::getId));
    }

    default PageResult<MarketplaceOrderDO> selectAdminPage(MarketplaceOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MarketplaceOrderDO>()
                .likeIfPresent(MarketplaceOrderDO::getOrderNo, reqVO.getOrderNo())
                .eqIfPresent(MarketplaceOrderDO::getMemberId, reqVO.getMemberId())
                .eqIfPresent(MarketplaceOrderDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(BaseDO::getCreateTime, reqVO.getCreateTime())
                .exists(reqVO.getMerchantId() != null,
                        "SELECT 1 FROM marketplace_merchant_order mo WHERE mo.platform_order_id = marketplace_order.id"
                                + " AND mo.merchant_id = " + reqVO.getMerchantId())
                .orderByDesc(MarketplaceOrderDO::getId));
    }

    default public int cancelWaitPay(Long id, Long memberId, String cancelReason) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceOrderDO>()
                .eq(MarketplaceOrderDO::getId, id)
                .eq(MarketplaceOrderDO::getMemberId, memberId)
                .eq(MarketplaceOrderDO::getStatus, "WAIT_PAY")
                .set(MarketplaceOrderDO::getStatus, "CANCELLED")
                .set(MarketplaceOrderDO::getCancelReason, cancelReason)
                .set(MarketplaceOrderDO::getCancelTime, LocalDateTime.now()));
    }

    default public int closeWaitPay(Long id, String cancelReason) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceOrderDO>()
                .eq(MarketplaceOrderDO::getId, id)
                .eq(MarketplaceOrderDO::getStatus, "WAIT_PAY")
                .set(MarketplaceOrderDO::getStatus, "CANCELLED")
                .set(MarketplaceOrderDO::getCancelReason, cancelReason)
                .set(MarketplaceOrderDO::getCancelTime, LocalDateTime.now()));
    }

    default public List<MarketplaceOrderDO> selectExpiredWaitPay(LocalDateTime threshold, int limit) {
        return this.selectList(new LambdaQueryWrapperX<MarketplaceOrderDO>()
                .eq(MarketplaceOrderDO::getStatus, "WAIT_PAY")
                .lt(BaseDO::getCreateTime, threshold)
                .orderByAsc(MarketplaceOrderDO::getId)
                .last("LIMIT " + limit));
    }

    default public int markCompleted(Long id, LocalDateTime finishTime) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceOrderDO>()
                .eq(MarketplaceOrderDO::getId, id)
                .eq(MarketplaceOrderDO::getStatus, "PAID")
                .set(MarketplaceOrderDO::getStatus, "COMPLETED")
                .set(MarketplaceOrderDO::getFinishTime, finishTime));
    }

    default public int bindPayOrder(Long id, Long memberId, Long payOrderId) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceOrderDO>()
                .eq(MarketplaceOrderDO::getId, id)
                .eq(MarketplaceOrderDO::getMemberId, memberId)
                .eq(MarketplaceOrderDO::getStatus, "WAIT_PAY")
                .and(wrapper -> wrapper.isNull(MarketplaceOrderDO::getPayOrderId)
                        .or().eq(MarketplaceOrderDO::getPayOrderId, payOrderId))
                .set(MarketplaceOrderDO::getPayOrderId, payOrderId));
    }

    default public int markPaid(Long id, Long payOrderId, LocalDateTime payTime) {
        return this.update(null, new LambdaUpdateWrapper<MarketplaceOrderDO>()
                .eq(MarketplaceOrderDO::getId, id)
                .eq(MarketplaceOrderDO::getStatus, "WAIT_PAY")
                .eq(MarketplaceOrderDO::getPayOrderId, payOrderId)
                .set(MarketplaceOrderDO::getStatus, "PAID")
                .set(MarketplaceOrderDO::getPayTime, payTime));
    }
}
