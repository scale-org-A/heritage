/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotNull
 *  lombok.Generated
 */
package cn.iocoder.yudao.module.marketplace.controller.app.order.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Generated;

public class AppMarketplaceOrderPayReqVO {
    @NotNull
    private Long orderId;

    @Generated
    public AppMarketplaceOrderPayReqVO() {
    }

    @Generated
    public Long getOrderId() {
        return this.orderId;
    }

    @Generated
    public AppMarketplaceOrderPayReqVO setOrderId(Long l) {
        this.orderId = l;
        return this;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AppMarketplaceOrderPayReqVO)) {
            return false;
        }
        AppMarketplaceOrderPayReqVO appMarketplaceOrderPayReqVO = (AppMarketplaceOrderPayReqVO)object;
        if (!appMarketplaceOrderPayReqVO.canEqual(this)) {
            return false;
        }
        Long l = this.getOrderId();
        Long l2 = appMarketplaceOrderPayReqVO.getOrderId();
        return !(l == null ? l2 != null : !((Object)l).equals(l2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof AppMarketplaceOrderPayReqVO;
    }

    @Generated
    public int hashCode() {
        int n = 1;
        Long l = this.getOrderId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        return n;
    }

    @Generated
    public String toString() {
        return "AppMarketplaceOrderPayReqVO(orderId=" + this.getOrderId() + ")";
    }
}

