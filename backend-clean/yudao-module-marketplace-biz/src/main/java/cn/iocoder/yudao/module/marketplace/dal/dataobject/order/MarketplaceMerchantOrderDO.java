/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO
 *  com.baomidou.mybatisplus.annotation.TableId
 *  com.baomidou.mybatisplus.annotation.TableName
 *  lombok.Generated
 */
package cn.iocoder.yudao.module.marketplace.dal.dataobject.order;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Generated;

@TableName(value="marketplace_merchant_order")
public class MarketplaceMerchantOrderDO
extends BaseDO {
    @TableId
    private Long id;
    private String merchantOrderNo;
    private Long platformOrderId;
    private Long merchantId;
    private Long shopId;
    private String status;
    private Long goodsAmount;
    private Long discountAmount;
    private Long deliveryAmount;
    private Long payAmount;
    private Long refundAmount;
    private String merchantNameSnapshot;
    private String shopNameSnapshot;
    private String shippingType;
    private String logisticsCompanyCode;
    private String logisticsCompanyName;
    private String trackingNo;
    private LocalDateTime shipTime;
    private LocalDateTime receiveTime;
    private LocalDateTime finishTime;
    private String deliveryRemark;
    private Integer version;

    @Generated
    public MarketplaceMerchantOrderDO() {
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getMerchantOrderNo() {
        return this.merchantOrderNo;
    }

    @Generated
    public Long getPlatformOrderId() {
        return this.platformOrderId;
    }

    @Generated
    public Long getMerchantId() {
        return this.merchantId;
    }

    @Generated
    public Long getShopId() {
        return this.shopId;
    }

    @Generated
    public String getStatus() {
        return this.status;
    }

    @Generated
    public Long getGoodsAmount() {
        return this.goodsAmount;
    }

    @Generated
    public Long getDiscountAmount() {
        return this.discountAmount;
    }

    @Generated
    public Long getDeliveryAmount() {
        return this.deliveryAmount;
    }

    @Generated
    public Long getPayAmount() {
        return this.payAmount;
    }

    @Generated
    public Long getRefundAmount() {
        return this.refundAmount;
    }

    @Generated
    public String getMerchantNameSnapshot() {
        return this.merchantNameSnapshot;
    }

    @Generated
    public String getShopNameSnapshot() {
        return this.shopNameSnapshot;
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
    public LocalDateTime getShipTime() {
        return this.shipTime;
    }

    @Generated
    public LocalDateTime getReceiveTime() {
        return this.receiveTime;
    }

    @Generated
    public LocalDateTime getFinishTime() {
        return this.finishTime;
    }

    @Generated
    public String getDeliveryRemark() {
        return this.deliveryRemark;
    }

    @Generated
    public Integer getVersion() {
        return this.version;
    }

    @Generated
    public MarketplaceMerchantOrderDO setId(Long l) {
        this.id = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setMerchantOrderNo(String string) {
        this.merchantOrderNo = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setPlatformOrderId(Long l) {
        this.platformOrderId = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setMerchantId(Long l) {
        this.merchantId = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setShopId(Long l) {
        this.shopId = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setStatus(String string) {
        this.status = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setGoodsAmount(Long l) {
        this.goodsAmount = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setDiscountAmount(Long l) {
        this.discountAmount = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setDeliveryAmount(Long l) {
        this.deliveryAmount = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setPayAmount(Long l) {
        this.payAmount = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setRefundAmount(Long l) {
        this.refundAmount = l;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setMerchantNameSnapshot(String string) {
        this.merchantNameSnapshot = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setShopNameSnapshot(String string) {
        this.shopNameSnapshot = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setShippingType(String string) {
        this.shippingType = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setLogisticsCompanyCode(String string) {
        this.logisticsCompanyCode = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setLogisticsCompanyName(String string) {
        this.logisticsCompanyName = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setTrackingNo(String string) {
        this.trackingNo = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setShipTime(LocalDateTime localDateTime) {
        this.shipTime = localDateTime;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setReceiveTime(LocalDateTime localDateTime) {
        this.receiveTime = localDateTime;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setFinishTime(LocalDateTime localDateTime) {
        this.finishTime = localDateTime;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setDeliveryRemark(String string) {
        this.deliveryRemark = string;
        return this;
    }

    @Generated
    public MarketplaceMerchantOrderDO setVersion(Integer n) {
        this.version = n;
        return this;
    }

    @Generated
    public String toString() {
        return "MarketplaceMerchantOrderDO(super=" + super.toString() + ", id=" + this.getId() + ", merchantOrderNo=" + this.getMerchantOrderNo() + ", platformOrderId=" + this.getPlatformOrderId() + ", merchantId=" + this.getMerchantId() + ", shopId=" + this.getShopId() + ", status=" + this.getStatus() + ", goodsAmount=" + this.getGoodsAmount() + ", discountAmount=" + this.getDiscountAmount() + ", deliveryAmount=" + this.getDeliveryAmount() + ", payAmount=" + this.getPayAmount() + ", refundAmount=" + this.getRefundAmount() + ", merchantNameSnapshot=" + this.getMerchantNameSnapshot() + ", shopNameSnapshot=" + this.getShopNameSnapshot() + ", shippingType=" + this.getShippingType() + ", logisticsCompanyCode=" + this.getLogisticsCompanyCode() + ", logisticsCompanyName=" + this.getLogisticsCompanyName() + ", trackingNo=" + this.getTrackingNo() + ", shipTime=" + String.valueOf(this.getShipTime()) + ", receiveTime=" + String.valueOf(this.getReceiveTime()) + ", finishTime=" + String.valueOf(this.getFinishTime()) + ", deliveryRemark=" + this.getDeliveryRemark() + ", version=" + this.getVersion() + ")";
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MarketplaceMerchantOrderDO)) {
            return false;
        }
        MarketplaceMerchantOrderDO marketplaceMerchantOrderDO = (MarketplaceMerchantOrderDO)((Object)object);
        if (!marketplaceMerchantOrderDO.canEqual((Object)this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        Long l = this.getId();
        Long l2 = marketplaceMerchantOrderDO.getId();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        Long l3 = this.getPlatformOrderId();
        Long l4 = marketplaceMerchantOrderDO.getPlatformOrderId();
        if (l3 == null ? l4 != null : !((Object)l3).equals(l4)) {
            return false;
        }
        Long l5 = this.getMerchantId();
        Long l6 = marketplaceMerchantOrderDO.getMerchantId();
        if (l5 == null ? l6 != null : !((Object)l5).equals(l6)) {
            return false;
        }
        Long l7 = this.getShopId();
        Long l8 = marketplaceMerchantOrderDO.getShopId();
        if (l7 == null ? l8 != null : !((Object)l7).equals(l8)) {
            return false;
        }
        Long l9 = this.getGoodsAmount();
        Long l10 = marketplaceMerchantOrderDO.getGoodsAmount();
        if (l9 == null ? l10 != null : !((Object)l9).equals(l10)) {
            return false;
        }
        Long l11 = this.getDiscountAmount();
        Long l12 = marketplaceMerchantOrderDO.getDiscountAmount();
        if (l11 == null ? l12 != null : !((Object)l11).equals(l12)) {
            return false;
        }
        Long l13 = this.getDeliveryAmount();
        Long l14 = marketplaceMerchantOrderDO.getDeliveryAmount();
        if (l13 == null ? l14 != null : !((Object)l13).equals(l14)) {
            return false;
        }
        Long l15 = this.getPayAmount();
        Long l16 = marketplaceMerchantOrderDO.getPayAmount();
        if (l15 == null ? l16 != null : !((Object)l15).equals(l16)) {
            return false;
        }
        Long l17 = this.getRefundAmount();
        Long l18 = marketplaceMerchantOrderDO.getRefundAmount();
        if (l17 == null ? l18 != null : !((Object)l17).equals(l18)) {
            return false;
        }
        Integer n = this.getVersion();
        Integer n2 = marketplaceMerchantOrderDO.getVersion();
        if (n == null ? n2 != null : !((Object)n).equals(n2)) {
            return false;
        }
        String string = this.getMerchantOrderNo();
        String string2 = marketplaceMerchantOrderDO.getMerchantOrderNo();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getStatus();
        String string4 = marketplaceMerchantOrderDO.getStatus();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getMerchantNameSnapshot();
        String string6 = marketplaceMerchantOrderDO.getMerchantNameSnapshot();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        String string7 = this.getShopNameSnapshot();
        String string8 = marketplaceMerchantOrderDO.getShopNameSnapshot();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        String string9 = this.getShippingType();
        String string10 = marketplaceMerchantOrderDO.getShippingType();
        if (string9 == null ? string10 != null : !string9.equals(string10)) {
            return false;
        }
        String string11 = this.getLogisticsCompanyCode();
        String string12 = marketplaceMerchantOrderDO.getLogisticsCompanyCode();
        if (string11 == null ? string12 != null : !string11.equals(string12)) {
            return false;
        }
        String string13 = this.getLogisticsCompanyName();
        String string14 = marketplaceMerchantOrderDO.getLogisticsCompanyName();
        if (string13 == null ? string14 != null : !string13.equals(string14)) {
            return false;
        }
        String string15 = this.getTrackingNo();
        String string16 = marketplaceMerchantOrderDO.getTrackingNo();
        if (string15 == null ? string16 != null : !string15.equals(string16)) {
            return false;
        }
        LocalDateTime localDateTime = this.getShipTime();
        LocalDateTime localDateTime2 = marketplaceMerchantOrderDO.getShipTime();
        if (localDateTime == null ? localDateTime2 != null : !((Object)localDateTime).equals(localDateTime2)) {
            return false;
        }
        LocalDateTime localDateTime3 = this.getReceiveTime();
        LocalDateTime localDateTime4 = marketplaceMerchantOrderDO.getReceiveTime();
        if (localDateTime3 == null ? localDateTime4 != null : !((Object)localDateTime3).equals(localDateTime4)) {
            return false;
        }
        LocalDateTime localDateTime5 = this.getFinishTime();
        LocalDateTime localDateTime6 = marketplaceMerchantOrderDO.getFinishTime();
        if (localDateTime5 == null ? localDateTime6 != null : !((Object)localDateTime5).equals(localDateTime6)) {
            return false;
        }
        String string17 = this.getDeliveryRemark();
        String string18 = marketplaceMerchantOrderDO.getDeliveryRemark();
        return !(string17 == null ? string18 != null : !string17.equals(string18));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof MarketplaceMerchantOrderDO;
    }

    @Generated
    public int hashCode() {
        int n = super.hashCode();
        Long l = this.getId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        Long l2 = this.getPlatformOrderId();
        n = n * 59 + (l2 == null ? 43 : ((Object)l2).hashCode());
        Long l3 = this.getMerchantId();
        n = n * 59 + (l3 == null ? 43 : ((Object)l3).hashCode());
        Long l4 = this.getShopId();
        n = n * 59 + (l4 == null ? 43 : ((Object)l4).hashCode());
        Long l5 = this.getGoodsAmount();
        n = n * 59 + (l5 == null ? 43 : ((Object)l5).hashCode());
        Long l6 = this.getDiscountAmount();
        n = n * 59 + (l6 == null ? 43 : ((Object)l6).hashCode());
        Long l7 = this.getDeliveryAmount();
        n = n * 59 + (l7 == null ? 43 : ((Object)l7).hashCode());
        Long l8 = this.getPayAmount();
        n = n * 59 + (l8 == null ? 43 : ((Object)l8).hashCode());
        Long l9 = this.getRefundAmount();
        n = n * 59 + (l9 == null ? 43 : ((Object)l9).hashCode());
        Integer n2 = this.getVersion();
        n = n * 59 + (n2 == null ? 43 : ((Object)n2).hashCode());
        String string = this.getMerchantOrderNo();
        n = n * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getStatus();
        n = n * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getMerchantNameSnapshot();
        n = n * 59 + (string3 == null ? 43 : string3.hashCode());
        String string4 = this.getShopNameSnapshot();
        n = n * 59 + (string4 == null ? 43 : string4.hashCode());
        String string5 = this.getShippingType();
        n = n * 59 + (string5 == null ? 43 : string5.hashCode());
        String string6 = this.getLogisticsCompanyCode();
        n = n * 59 + (string6 == null ? 43 : string6.hashCode());
        String string7 = this.getLogisticsCompanyName();
        n = n * 59 + (string7 == null ? 43 : string7.hashCode());
        String string8 = this.getTrackingNo();
        n = n * 59 + (string8 == null ? 43 : string8.hashCode());
        LocalDateTime localDateTime = this.getShipTime();
        n = n * 59 + (localDateTime == null ? 43 : ((Object)localDateTime).hashCode());
        LocalDateTime localDateTime2 = this.getReceiveTime();
        n = n * 59 + (localDateTime2 == null ? 43 : ((Object)localDateTime2).hashCode());
        LocalDateTime localDateTime3 = this.getFinishTime();
        n = n * 59 + (localDateTime3 == null ? 43 : ((Object)localDateTime3).hashCode());
        String string9 = this.getDeliveryRemark();
        n = n * 59 + (string9 == null ? 43 : string9.hashCode());
        return n;
    }
}

