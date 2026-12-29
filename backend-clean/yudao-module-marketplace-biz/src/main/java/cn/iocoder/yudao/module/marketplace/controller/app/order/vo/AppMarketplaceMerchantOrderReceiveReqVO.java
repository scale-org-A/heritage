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

public class AppMarketplaceMerchantOrderReceiveReqVO {
    @NotNull
    private Long merchantOrderId;

    @Generated
    public AppMarketplaceMerchantOrderReceiveReqVO() {
    }

    @Generated
    public Long getMerchantOrderId() {
        return this.merchantOrderId;
    }

    @Generated
    public AppMarketplaceMerchantOrderReceiveReqVO setMerchantOrderId(Long l) {
        this.merchantOrderId = l;
        return this;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AppMarketplaceMerchantOrderReceiveReqVO)) {
            return false;
        }
        AppMarketplaceMerchantOrderReceiveReqVO appMarketplaceMerchantOrderReceiveReqVO = (AppMarketplaceMerchantOrderReceiveReqVO)object;
        if (!appMarketplaceMerchantOrderReceiveReqVO.canEqual(this)) {
            return false;
        }
        Long l = this.getMerchantOrderId();
        Long l2 = appMarketplaceMerchantOrderReceiveReqVO.getMerchantOrderId();
        return !(l == null ? l2 != null : !((Object)l).equals(l2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof AppMarketplaceMerchantOrderReceiveReqVO;
    }

    @Generated
    public int hashCode() {
        int n = 1;
        Long l = this.getMerchantOrderId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        return n;
    }

    @Generated
    public String toString() {
        return "AppMarketplaceMerchantOrderReceiveReqVO(merchantOrderId=" + this.getMerchantOrderId() + ")";
    }
}

