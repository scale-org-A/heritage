/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cn.iocoder.yudao.module.marketplace.controller.app.order.vo;

import lombok.Generated;

public class AppMarketplaceOrderPayRespVO {
    private Long orderId;
    private Long payOrderId;
    private Long payAmount;
    private Integer payStatus;

    @Generated
    public AppMarketplaceOrderPayRespVO() {
    }

    @Generated
    public Long getOrderId() {
        return this.orderId;
    }

    @Generated
    public Long getPayOrderId() {
        return this.payOrderId;
    }

    @Generated
    public Long getPayAmount() {
        return this.payAmount;
    }

    @Generated
    public Integer getPayStatus() {
        return this.payStatus;
    }

    @Generated
    public AppMarketplaceOrderPayRespVO setOrderId(Long l) {
        this.orderId = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderPayRespVO setPayOrderId(Long l) {
        this.payOrderId = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderPayRespVO setPayAmount(Long l) {
        this.payAmount = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderPayRespVO setPayStatus(Integer n) {
        this.payStatus = n;
        return this;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AppMarketplaceOrderPayRespVO)) {
            return false;
        }
        AppMarketplaceOrderPayRespVO appMarketplaceOrderPayRespVO = (AppMarketplaceOrderPayRespVO)object;
        if (!appMarketplaceOrderPayRespVO.canEqual(this)) {
            return false;
        }
        Long l = this.getOrderId();
        Long l2 = appMarketplaceOrderPayRespVO.getOrderId();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        Long l3 = this.getPayOrderId();
        Long l4 = appMarketplaceOrderPayRespVO.getPayOrderId();
        if (l3 == null ? l4 != null : !((Object)l3).equals(l4)) {
            return false;
        }
        Long l5 = this.getPayAmount();
        Long l6 = appMarketplaceOrderPayRespVO.getPayAmount();
        if (l5 == null ? l6 != null : !((Object)l5).equals(l6)) {
            return false;
        }
        Integer n = this.getPayStatus();
        Integer n2 = appMarketplaceOrderPayRespVO.getPayStatus();
        return !(n == null ? n2 != null : !((Object)n).equals(n2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof AppMarketplaceOrderPayRespVO;
    }

    @Generated
    public int hashCode() {
        int n = 1;
        Long l = this.getOrderId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        Long l2 = this.getPayOrderId();
        n = n * 59 + (l2 == null ? 43 : ((Object)l2).hashCode());
        Long l3 = this.getPayAmount();
        n = n * 59 + (l3 == null ? 43 : ((Object)l3).hashCode());
        Integer n2 = this.getPayStatus();
        n = n * 59 + (n2 == null ? 43 : ((Object)n2).hashCode());
        return n;
    }

    @Generated
    public String toString() {
        return "AppMarketplaceOrderPayRespVO(orderId=" + this.getOrderId() + ", payOrderId=" + this.getPayOrderId() + ", payAmount=" + this.getPayAmount() + ", payStatus=" + this.getPayStatus() + ")";
    }
}

