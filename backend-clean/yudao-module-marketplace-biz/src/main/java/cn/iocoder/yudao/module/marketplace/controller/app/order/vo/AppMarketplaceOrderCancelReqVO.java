/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotNull
 *  jakarta.validation.constraints.Size
 *  lombok.Generated
 */
package cn.iocoder.yudao.module.marketplace.controller.app.order.vo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Generated;

public class AppMarketplaceOrderCancelReqVO {
    @NotNull
    private Long id;
    @Size(max=100)
    private @Size(max=100) String reason;

    @Generated
    public AppMarketplaceOrderCancelReqVO() {
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getReason() {
        return this.reason;
    }

    @Generated
    public AppMarketplaceOrderCancelReqVO setId(Long l) {
        this.id = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderCancelReqVO setReason(String string) {
        this.reason = string;
        return this;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AppMarketplaceOrderCancelReqVO)) {
            return false;
        }
        AppMarketplaceOrderCancelReqVO appMarketplaceOrderCancelReqVO = (AppMarketplaceOrderCancelReqVO)object;
        if (!appMarketplaceOrderCancelReqVO.canEqual(this)) {
            return false;
        }
        Long l = this.getId();
        Long l2 = appMarketplaceOrderCancelReqVO.getId();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        String string = this.getReason();
        String string2 = appMarketplaceOrderCancelReqVO.getReason();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof AppMarketplaceOrderCancelReqVO;
    }

    @Generated
    public int hashCode() {
        int n = 1;
        Long l = this.getId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        String string = this.getReason();
        n = n * 59 + (string == null ? 43 : string.hashCode());
        return n;
    }

    @Generated
    public String toString() {
        return "AppMarketplaceOrderCancelReqVO(id=" + this.getId() + ", reason=" + this.getReason() + ")";
    }
}

