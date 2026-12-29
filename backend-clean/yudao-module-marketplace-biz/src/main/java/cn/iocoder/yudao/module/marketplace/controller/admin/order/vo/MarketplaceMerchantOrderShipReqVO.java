/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.NotNull
 *  lombok.Generated
 */
package cn.iocoder.yudao.module.marketplace.controller.admin.order.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Generated;

public class MarketplaceMerchantOrderShipReqVO {
    @NotNull
    private Long merchantOrderId;
    @NotBlank
    private String shippingType;
    private String logisticsCompanyCode;
    private String logisticsCompanyName;
    private String trackingNo;
    private String deliveryRemark;

    @Generated
    public MarketplaceMerchantOrderShipReqVO() {
    }

    @Generated
    public Long getMerchantOrderId() {
        return this.merchantOrderId;
    }

    @Generated
    public String getShippingType() {
        return this.shippingType;
    }

    @Generated
    public String getLogisticsCompanyCode() {
        return this.logisticsCompanyCode;
    }

    @Generated
    public String getLogisticsCompanyName() {
        return this.logisticsCompanyName;
    }

    @Generated
    public String getTrackingNo() {
        return this.trackingNo;
    }

    @Generated
    public String getDeliveryRemark() {
        return this.deliveryRemark;
    }

    @Generated
    public MarketplaceMerchantOrderShipReqVO setMerchantOrderId(Long l) {
        this.merchantOrderId = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderShipReqVO setShippingType(String string) {
        this.shippingType = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderShipReqVO setLogisticsCompanyCode(String string) {
        this.logisticsCompanyCode = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderShipReqVO setLogisticsCompanyName(String string) {
        this.logisticsCompanyName = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderShipReqVO setTrackingNo(String string) {
        this.trackingNo = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderShipReqVO setDeliveryRemark(String string) {
        this.deliveryRemark = string;
        return this;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MarketplaceMerchantOrderShipReqVO)) {
            return false;
        }
        MarketplaceMerchantOrderShipReqVO marketplaceMerchantOrderShipReqVO = (MarketplaceMerchantOrderShipReqVO)object;
        if (!marketplaceMerchantOrderShipReqVO.canEqual(this)) {
            return false;
        }
        Long l = this.getMerchantOrderId();
        Long l2 = marketplaceMerchantOrderShipReqVO.getMerchantOrderId();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        String string = this.getShippingType();
        String string2 = marketplaceMerchantOrderShipReqVO.getShippingType();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getLogisticsCompanyCode();
        String string4 = marketplaceMerchantOrderShipReqVO.getLogisticsCompanyCode();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getLogisticsCompanyName();
        String string6 = marketplaceMerchantOrderShipReqVO.getLogisticsCompanyName();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        String string7 = this.getTrackingNo();
        String string8 = marketplaceMerchantOrderShipReqVO.getTrackingNo();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        String string9 = this.getDeliveryRemark();
        String string10 = marketplaceMerchantOrderShipReqVO.getDeliveryRemark();
        return !(string9 == null ? string10 != null : !string9.equals(string10));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof MarketplaceMerchantOrderShipReqVO;
    }

    @Generated
    public int hashCode() {
        int n = 1;
        Long l = this.getMerchantOrderId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        String string = this.getShippingType();
        n = n * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getLogisticsCompanyCode();
        n = n * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getLogisticsCompanyName();
        n = n * 59 + (string3 == null ? 43 : string3.hashCode());
        String string4 = this.getTrackingNo();
        n = n * 59 + (string4 == null ? 43 : string4.hashCode());
        String string5 = this.getDeliveryRemark();
        n = n * 59 + (string5 == null ? 43 : string5.hashCode());
        return n;
    }

    @Generated
    public String toString() {
        return "MarketplaceMerchantOrderShipReqVO(merchantOrderId=" + this.getMerchantOrderId() + ", shippingType=" + this.getShippingType() + ", logisticsCompanyCode=" + this.getLogisticsCompanyCode() + ", logisticsCompanyName=" + this.getLogisticsCompanyName() + ", trackingNo=" + this.getTrackingNo() + ", deliveryRemark=" + this.getDeliveryRemark() + ")";
    }
}

