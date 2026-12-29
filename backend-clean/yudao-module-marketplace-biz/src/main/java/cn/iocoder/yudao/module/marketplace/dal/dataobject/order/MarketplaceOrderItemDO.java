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
import lombok.Generated;

@TableName(value="marketplace_order_item")
public class MarketplaceOrderItemDO
extends BaseDO {
    @TableId
    private Long id;
    private Long platformOrderId;
    private Long merchantOrderId;
    private Long spuId;
    private Long skuId;
    private String productName;
    private String skuProperties;
    private String picUrl;
    private Long price;
    private Integer count;
    private Long totalAmount;
    private Long merchantId;
    private Long shopId;
    private String refundStatus;
    private Long refundAmount;
    private Integer refundedCount;

    @Generated
    public MarketplaceOrderItemDO() {
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getPlatformOrderId() {
        return this.platformOrderId;
    }

    @Generated
    public Long getMerchantOrderId() {
        return this.merchantOrderId;
    }

    @Generated
    public Long getSpuId() {
        return this.spuId;
    }

    @Generated
    public Long getSkuId() {
        return this.skuId;
    }

    @Generated
    public String getProductName() {
        return this.productName;
    }

    @Generated
    public String getSkuProperties() {
        return this.skuProperties;
    }

    @Generated
    public String getPicUrl() {
        return this.picUrl;
    }

    @Generated
    public Long getPrice() {
        return this.price;
    }

    @Generated
    public Integer getCount() {
        return this.count;
    }

    @Generated
    public Long getTotalAmount() {
        return this.totalAmount;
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
    public String getRefundStatus() {
        return this.refundStatus;
    }

    @Generated
    public Long getRefundAmount() {
        return this.refundAmount;
    }

    @Generated
    public Integer getRefundedCount() {
        return this.refundedCount;
    }

    @Generated
    public MarketplaceOrderItemDO setId(Long l) {
        this.id = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setPlatformOrderId(Long l) {
        this.platformOrderId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setMerchantOrderId(Long l) {
        this.merchantOrderId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setSpuId(Long l) {
        this.spuId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setSkuId(Long l) {
        this.skuId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setProductName(String string) {
        this.productName = string;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setSkuProperties(String string) {
        this.skuProperties = string;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setPicUrl(String string) {
        this.picUrl = string;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setPrice(Long l) {
        this.price = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setCount(Integer n) {
        this.count = n;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setTotalAmount(Long l) {
        this.totalAmount = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setMerchantId(Long l) {
        this.merchantId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setShopId(Long l) {
        this.shopId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setRefundStatus(String string) {
        this.refundStatus = string;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setRefundAmount(Long l) {
        this.refundAmount = l;
        return this;
    }

    @Generated
    public MarketplaceOrderItemDO setRefundedCount(Integer n) {
        this.refundedCount = n;
        return this;
    }

    @Generated
    public String toString() {
        return "MarketplaceOrderItemDO(super=" + super.toString() + ", id=" + this.getId() + ", platformOrderId=" + this.getPlatformOrderId() + ", merchantOrderId=" + this.getMerchantOrderId() + ", spuId=" + this.getSpuId() + ", skuId=" + this.getSkuId() + ", productName=" + this.getProductName() + ", skuProperties=" + this.getSkuProperties() + ", picUrl=" + this.getPicUrl() + ", price=" + this.getPrice() + ", count=" + this.getCount() + ", totalAmount=" + this.getTotalAmount() + ", merchantId=" + this.getMerchantId() + ", shopId=" + this.getShopId() + ", refundStatus=" + this.getRefundStatus() + ", refundAmount=" + this.getRefundAmount() + ", refundedCount=" + this.getRefundedCount() + ")";
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MarketplaceOrderItemDO)) {
            return false;
        }
        MarketplaceOrderItemDO marketplaceOrderItemDO = (MarketplaceOrderItemDO)((Object)object);
        if (!marketplaceOrderItemDO.canEqual((Object)this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        Long l = this.getId();
        Long l2 = marketplaceOrderItemDO.getId();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        Long l3 = this.getPlatformOrderId();
        Long l4 = marketplaceOrderItemDO.getPlatformOrderId();
        if (l3 == null ? l4 != null : !((Object)l3).equals(l4)) {
            return false;
        }
        Long l5 = this.getMerchantOrderId();
        Long l6 = marketplaceOrderItemDO.getMerchantOrderId();
        if (l5 == null ? l6 != null : !((Object)l5).equals(l6)) {
            return false;
        }
        Long l7 = this.getSpuId();
        Long l8 = marketplaceOrderItemDO.getSpuId();
        if (l7 == null ? l8 != null : !((Object)l7).equals(l8)) {
            return false;
        }
        Long l9 = this.getSkuId();
        Long l10 = marketplaceOrderItemDO.getSkuId();
        if (l9 == null ? l10 != null : !((Object)l9).equals(l10)) {
            return false;
        }
        Long l11 = this.getPrice();
        Long l12 = marketplaceOrderItemDO.getPrice();
        if (l11 == null ? l12 != null : !((Object)l11).equals(l12)) {
            return false;
        }
        Integer n = this.getCount();
        Integer n2 = marketplaceOrderItemDO.getCount();
        if (n == null ? n2 != null : !((Object)n).equals(n2)) {
            return false;
        }
        Long l13 = this.getTotalAmount();
        Long l14 = marketplaceOrderItemDO.getTotalAmount();
        if (l13 == null ? l14 != null : !((Object)l13).equals(l14)) {
            return false;
        }
        Long l15 = this.getMerchantId();
        Long l16 = marketplaceOrderItemDO.getMerchantId();
        if (l15 == null ? l16 != null : !((Object)l15).equals(l16)) {
            return false;
        }
        Long l17 = this.getShopId();
        Long l18 = marketplaceOrderItemDO.getShopId();
        if (l17 == null ? l18 != null : !((Object)l17).equals(l18)) {
            return false;
        }
        Long l19 = this.getRefundAmount();
        Long l20 = marketplaceOrderItemDO.getRefundAmount();
        if (l19 == null ? l20 != null : !((Object)l19).equals(l20)) {
            return false;
        }
        Integer n3 = this.getRefundedCount();
        Integer n4 = marketplaceOrderItemDO.getRefundedCount();
        if (n3 == null ? n4 != null : !((Object)n3).equals(n4)) {
            return false;
        }
        String string = this.getProductName();
        String string2 = marketplaceOrderItemDO.getProductName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getSkuProperties();
        String string4 = marketplaceOrderItemDO.getSkuProperties();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getPicUrl();
        String string6 = marketplaceOrderItemDO.getPicUrl();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        String string7 = this.getRefundStatus();
        String string8 = marketplaceOrderItemDO.getRefundStatus();
        return !(string7 == null ? string8 != null : !string7.equals(string8));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof MarketplaceOrderItemDO;
    }

    @Generated
    public int hashCode() {
        int n = super.hashCode();
        Long l = this.getId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        Long l2 = this.getPlatformOrderId();
        n = n * 59 + (l2 == null ? 43 : ((Object)l2).hashCode());
        Long l3 = this.getMerchantOrderId();
        n = n * 59 + (l3 == null ? 43 : ((Object)l3).hashCode());
        Long l4 = this.getSpuId();
        n = n * 59 + (l4 == null ? 43 : ((Object)l4).hashCode());
        Long l5 = this.getSkuId();
        n = n * 59 + (l5 == null ? 43 : ((Object)l5).hashCode());
        Long l6 = this.getPrice();
        n = n * 59 + (l6 == null ? 43 : ((Object)l6).hashCode());
        Integer n2 = this.getCount();
        n = n * 59 + (n2 == null ? 43 : ((Object)n2).hashCode());
        Long l7 = this.getTotalAmount();
        n = n * 59 + (l7 == null ? 43 : ((Object)l7).hashCode());
        Long l8 = this.getMerchantId();
        n = n * 59 + (l8 == null ? 43 : ((Object)l8).hashCode());
        Long l9 = this.getShopId();
        n = n * 59 + (l9 == null ? 43 : ((Object)l9).hashCode());
        Long l10 = this.getRefundAmount();
        n = n * 59 + (l10 == null ? 43 : ((Object)l10).hashCode());
        Integer n3 = this.getRefundedCount();
        n = n * 59 + (n3 == null ? 43 : ((Object)n3).hashCode());
        String string = this.getProductName();
        n = n * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getSkuProperties();
        n = n * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getPicUrl();
        n = n * 59 + (string3 == null ? 43 : string3.hashCode());
        String string4 = this.getRefundStatus();
        n = n * 59 + (string4 == null ? 43 : string4.hashCode());
        return n;
    }
}

