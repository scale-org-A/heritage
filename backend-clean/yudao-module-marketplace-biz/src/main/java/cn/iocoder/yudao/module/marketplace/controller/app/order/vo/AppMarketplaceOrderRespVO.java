/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cn.iocoder.yudao.module.marketplace.controller.app.order.vo;

import java.time.LocalDateTime;
import java.util.List;
import lombok.Generated;

public class AppMarketplaceOrderRespVO {
    private Long id;
    private String orderNo;
    private String orderType;
    private String status;
    private Long goodsAmount;
    private Long discountAmount;
    private Long deliveryAmount;
    private Long payAmount;
    private Long payOrderId;
    private LocalDateTime payTime;
    private String receiverName;
    private String receiverMobile;
    private Integer receiverAreaId;
    private String receiverDetailAddress;
    private LocalDateTime createTime;
    private List<MerchantGroup> merchantOrders;

    @Generated
    public AppMarketplaceOrderRespVO() {
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getOrderNo() {
        return this.orderNo;
    }

    @Generated
    public String getOrderType() {
        return this.orderType;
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
    public Long getPayOrderId() {
        return this.payOrderId;
    }

    @Generated
    public LocalDateTime getPayTime() {
        return this.payTime;
    }

    @Generated
    public String getReceiverName() {
        return this.receiverName;
    }

    @Generated
    public String getReceiverMobile() {
        return this.receiverMobile;
    }

    @Generated
    public Integer getReceiverAreaId() {
        return this.receiverAreaId;
    }

    @Generated
    public String getReceiverDetailAddress() {
        return this.receiverDetailAddress;
    }

    @Generated
    public LocalDateTime getCreateTime() {
        return this.createTime;
    }

    @Generated
    public List<MerchantGroup> getMerchantOrders() {
        return this.merchantOrders;
    }

    @Generated
    public AppMarketplaceOrderRespVO setId(Long l) {
        this.id = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setOrderNo(String string) {
        this.orderNo = string;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setOrderType(String string) {
        this.orderType = string;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setStatus(String string) {
        this.status = string;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setGoodsAmount(Long l) {
        this.goodsAmount = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setDiscountAmount(Long l) {
        this.discountAmount = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setDeliveryAmount(Long l) {
        this.deliveryAmount = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setPayAmount(Long l) {
        this.payAmount = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setPayOrderId(Long l) {
        this.payOrderId = l;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setPayTime(LocalDateTime localDateTime) {
        this.payTime = localDateTime;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setReceiverName(String string) {
        this.receiverName = string;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setReceiverMobile(String string) {
        this.receiverMobile = string;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setReceiverAreaId(Integer n) {
        this.receiverAreaId = n;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setReceiverDetailAddress(String string) {
        this.receiverDetailAddress = string;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setCreateTime(LocalDateTime localDateTime) {
        this.createTime = localDateTime;
        return this;
    }

    @Generated
    public AppMarketplaceOrderRespVO setMerchantOrders(List<MerchantGroup> list) {
        this.merchantOrders = list;
        return this;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AppMarketplaceOrderRespVO)) {
            return false;
        }
        AppMarketplaceOrderRespVO appMarketplaceOrderRespVO = (AppMarketplaceOrderRespVO)object;
        if (!appMarketplaceOrderRespVO.canEqual(this)) {
            return false;
        }
        Long l = this.getId();
        Long l2 = appMarketplaceOrderRespVO.getId();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        Long l3 = this.getGoodsAmount();
        Long l4 = appMarketplaceOrderRespVO.getGoodsAmount();
        if (l3 == null ? l4 != null : !((Object)l3).equals(l4)) {
            return false;
        }
        Long l5 = this.getDiscountAmount();
        Long l6 = appMarketplaceOrderRespVO.getDiscountAmount();
        if (l5 == null ? l6 != null : !((Object)l5).equals(l6)) {
            return false;
        }
        Long l7 = this.getDeliveryAmount();
        Long l8 = appMarketplaceOrderRespVO.getDeliveryAmount();
        if (l7 == null ? l8 != null : !((Object)l7).equals(l8)) {
            return false;
        }
        Long l9 = this.getPayAmount();
        Long l10 = appMarketplaceOrderRespVO.getPayAmount();
        if (l9 == null ? l10 != null : !((Object)l9).equals(l10)) {
            return false;
        }
        Long l11 = this.getPayOrderId();
        Long l12 = appMarketplaceOrderRespVO.getPayOrderId();
        if (l11 == null ? l12 != null : !((Object)l11).equals(l12)) {
            return false;
        }
        Integer n = this.getReceiverAreaId();
        Integer n2 = appMarketplaceOrderRespVO.getReceiverAreaId();
        if (n == null ? n2 != null : !((Object)n).equals(n2)) {
            return false;
        }
        String string = this.getOrderNo();
        String string2 = appMarketplaceOrderRespVO.getOrderNo();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getOrderType();
        String string4 = appMarketplaceOrderRespVO.getOrderType();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getStatus();
        String string6 = appMarketplaceOrderRespVO.getStatus();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        LocalDateTime localDateTime = this.getPayTime();
        LocalDateTime localDateTime2 = appMarketplaceOrderRespVO.getPayTime();
        if (localDateTime == null ? localDateTime2 != null : !((Object)localDateTime).equals(localDateTime2)) {
            return false;
        }
        String string7 = this.getReceiverName();
        String string8 = appMarketplaceOrderRespVO.getReceiverName();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        String string9 = this.getReceiverMobile();
        String string10 = appMarketplaceOrderRespVO.getReceiverMobile();
        if (string9 == null ? string10 != null : !string9.equals(string10)) {
            return false;
        }
        String string11 = this.getReceiverDetailAddress();
        String string12 = appMarketplaceOrderRespVO.getReceiverDetailAddress();
        if (string11 == null ? string12 != null : !string11.equals(string12)) {
            return false;
        }
        LocalDateTime localDateTime3 = this.getCreateTime();
        LocalDateTime localDateTime4 = appMarketplaceOrderRespVO.getCreateTime();
        if (localDateTime3 == null ? localDateTime4 != null : !((Object)localDateTime3).equals(localDateTime4)) {
            return false;
        }
        List<MerchantGroup> list = this.getMerchantOrders();
        List<MerchantGroup> list2 = appMarketplaceOrderRespVO.getMerchantOrders();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof AppMarketplaceOrderRespVO;
    }

    @Generated
    public int hashCode() {
        int n = 1;
        Long l = this.getId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        Long l2 = this.getGoodsAmount();
        n = n * 59 + (l2 == null ? 43 : ((Object)l2).hashCode());
        Long l3 = this.getDiscountAmount();
        n = n * 59 + (l3 == null ? 43 : ((Object)l3).hashCode());
        Long l4 = this.getDeliveryAmount();
        n = n * 59 + (l4 == null ? 43 : ((Object)l4).hashCode());
        Long l5 = this.getPayAmount();
        n = n * 59 + (l5 == null ? 43 : ((Object)l5).hashCode());
        Long l6 = this.getPayOrderId();
        n = n * 59 + (l6 == null ? 43 : ((Object)l6).hashCode());
        Integer n2 = this.getReceiverAreaId();
        n = n * 59 + (n2 == null ? 43 : ((Object)n2).hashCode());
        String string = this.getOrderNo();
        n = n * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getOrderType();
        n = n * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getStatus();
        n = n * 59 + (string3 == null ? 43 : string3.hashCode());
        LocalDateTime localDateTime = this.getPayTime();
        n = n * 59 + (localDateTime == null ? 43 : ((Object)localDateTime).hashCode());
        String string4 = this.getReceiverName();
        n = n * 59 + (string4 == null ? 43 : string4.hashCode());
        String string5 = this.getReceiverMobile();
        n = n * 59 + (string5 == null ? 43 : string5.hashCode());
        String string6 = this.getReceiverDetailAddress();
        n = n * 59 + (string6 == null ? 43 : string6.hashCode());
        LocalDateTime localDateTime2 = this.getCreateTime();
        n = n * 59 + (localDateTime2 == null ? 43 : ((Object)localDateTime2).hashCode());
        List<MerchantGroup> list = this.getMerchantOrders();
        n = n * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n;
    }

    @Generated
    public String toString() {
        return "AppMarketplaceOrderRespVO(id=" + this.getId() + ", orderNo=" + this.getOrderNo() + ", orderType=" + this.getOrderType() + ", status=" + this.getStatus() + ", goodsAmount=" + this.getGoodsAmount() + ", discountAmount=" + this.getDiscountAmount() + ", deliveryAmount=" + this.getDeliveryAmount() + ", payAmount=" + this.getPayAmount() + ", payOrderId=" + this.getPayOrderId() + ", payTime=" + String.valueOf(this.getPayTime()) + ", receiverName=" + this.getReceiverName() + ", receiverMobile=" + this.getReceiverMobile() + ", receiverAreaId=" + this.getReceiverAreaId() + ", receiverDetailAddress=" + this.getReceiverDetailAddress() + ", createTime=" + String.valueOf(this.getCreateTime()) + ", merchantOrders=" + String.valueOf(this.getMerchantOrders()) + ")";
    }

    public static class Item {
        private Long id;
        private Long spuId;
        private Long skuId;
        private String productName;
        private String skuProperties;
        private String picUrl;
        private Long price;
        private Integer count;
        private Long totalAmount;

        @Generated
        public Item() {
        }

        @Generated
        public Long getId() {
            return this.id;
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
        public Item setId(Long l) {
            this.id = l;
            return this;
        }

        @Generated
        public Item setSpuId(Long l) {
            this.spuId = l;
            return this;
        }

        @Generated
        public Item setSkuId(Long l) {
            this.skuId = l;
            return this;
        }

        @Generated
        public Item setProductName(String string) {
            this.productName = string;
            return this;
        }

        @Generated
        public Item setSkuProperties(String string) {
            this.skuProperties = string;
            return this;
        }

        @Generated
        public Item setPicUrl(String string) {
            this.picUrl = string;
            return this;
        }

        @Generated
        public Item setPrice(Long l) {
            this.price = l;
            return this;
        }

        @Generated
        public Item setCount(Integer n) {
            this.count = n;
            return this;
        }

        @Generated
        public Item setTotalAmount(Long l) {
            this.totalAmount = l;
            return this;
        }

        @Generated
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof Item)) {
                return false;
            }
            Item item = (Item)object;
            if (!item.canEqual(this)) {
                return false;
            }
            Long l = this.getId();
            Long l2 = item.getId();
            if (l == null ? l2 != null : !((Object)l).equals(l2)) {
                return false;
            }
            Long l3 = this.getSpuId();
            Long l4 = item.getSpuId();
            if (l3 == null ? l4 != null : !((Object)l3).equals(l4)) {
                return false;
            }
            Long l5 = this.getSkuId();
            Long l6 = item.getSkuId();
            if (l5 == null ? l6 != null : !((Object)l5).equals(l6)) {
                return false;
            }
            Long l7 = this.getPrice();
            Long l8 = item.getPrice();
            if (l7 == null ? l8 != null : !((Object)l7).equals(l8)) {
                return false;
            }
            Integer n = this.getCount();
            Integer n2 = item.getCount();
            if (n == null ? n2 != null : !((Object)n).equals(n2)) {
                return false;
            }
            Long l9 = this.getTotalAmount();
            Long l10 = item.getTotalAmount();
            if (l9 == null ? l10 != null : !((Object)l9).equals(l10)) {
                return false;
            }
            String string = this.getProductName();
            String string2 = item.getProductName();
            if (string == null ? string2 != null : !string.equals(string2)) {
                return false;
            }
            String string3 = this.getSkuProperties();
            String string4 = item.getSkuProperties();
            if (string3 == null ? string4 != null : !string3.equals(string4)) {
                return false;
            }
            String string5 = this.getPicUrl();
            String string6 = item.getPicUrl();
            return !(string5 == null ? string6 != null : !string5.equals(string6));
        }

        @Generated
        protected boolean canEqual(Object object) {
            return object instanceof Item;
        }

        @Generated
        public int hashCode() {
            int n = 1;
            Long l = this.getId();
            n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
            Long l2 = this.getSpuId();
            n = n * 59 + (l2 == null ? 43 : ((Object)l2).hashCode());
            Long l3 = this.getSkuId();
            n = n * 59 + (l3 == null ? 43 : ((Object)l3).hashCode());
            Long l4 = this.getPrice();
            n = n * 59 + (l4 == null ? 43 : ((Object)l4).hashCode());
            Integer n2 = this.getCount();
            n = n * 59 + (n2 == null ? 43 : ((Object)n2).hashCode());
            Long l5 = this.getTotalAmount();
            n = n * 59 + (l5 == null ? 43 : ((Object)l5).hashCode());
            String string = this.getProductName();
            n = n * 59 + (string == null ? 43 : string.hashCode());
            String string2 = this.getSkuProperties();
            n = n * 59 + (string2 == null ? 43 : string2.hashCode());
            String string3 = this.getPicUrl();
            n = n * 59 + (string3 == null ? 43 : string3.hashCode());
            return n;
        }

        @Generated
        public String toString() {
            return "AppMarketplaceOrderRespVO.Item(id=" + this.getId() + ", spuId=" + this.getSpuId() + ", skuId=" + this.getSkuId() + ", productName=" + this.getProductName() + ", skuProperties=" + this.getSkuProperties() + ", picUrl=" + this.getPicUrl() + ", price=" + this.getPrice() + ", count=" + this.getCount() + ", totalAmount=" + this.getTotalAmount() + ")";
        }
    }

    public static class MerchantGroup {
        private Long id;
        private Long merchantId;
        private Long shopId;
        private String merchantName;
        private String shopName;
        private Long goodsAmount;
        private Long payAmount;
        private String status;
        private String shippingType;
        private String logisticsCompanyCode;
        private String logisticsCompanyName;
        private String trackingNo;
        private String deliveryRemark;
        private LocalDateTime shipTime;
        private LocalDateTime receiveTime;
        private LocalDateTime finishTime;
        private List<Item> items;

        @Generated
        public MerchantGroup() {
        }

        @Generated
        public Long getId() {
            return this.id;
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
        public String getMerchantName() {
            return this.merchantName;
        }

        @Generated
        public String getShopName() {
            return this.shopName;
        }

        @Generated
        public Long getGoodsAmount() {
            return this.goodsAmount;
        }

        @Generated
        public Long getPayAmount() {
            return this.payAmount;
        }

        @Generated
        public String getStatus() {
            return this.status;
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
        public List<Item> getItems() {
            return this.items;
        }

        @Generated
        public MerchantGroup setId(Long l) {
            this.id = l;
            return this;
        }

        @Generated
        public MerchantGroup setMerchantId(Long l) {
            this.merchantId = l;
            return this;
        }

        @Generated
        public MerchantGroup setShopId(Long l) {
            this.shopId = l;
            return this;
        }

        @Generated
        public MerchantGroup setMerchantName(String string) {
            this.merchantName = string;
            return this;
        }

        @Generated
        public MerchantGroup setShopName(String string) {
            this.shopName = string;
            return this;
        }

        @Generated
        public MerchantGroup setGoodsAmount(Long l) {
            this.goodsAmount = l;
            return this;
        }

        @Generated
        public MerchantGroup setPayAmount(Long l) {
            this.payAmount = l;
            return this;
        }

        @Generated
        public MerchantGroup setStatus(String string) {
            this.status = string;
            return this;
        }

        @Generated
        public MerchantGroup setShippingType(String string) {
            this.shippingType = string;
            return this;
        }

        @Generated
        public MerchantGroup setLogisticsCompanyCode(String string) {
            this.logisticsCompanyCode = string;
            return this;
        }

        @Generated
        public MerchantGroup setLogisticsCompanyName(String string) {
            this.logisticsCompanyName = string;
            return this;
        }

        @Generated
        public MerchantGroup setTrackingNo(String string) {
            this.trackingNo = string;
            return this;
        }

        @Generated
        public MerchantGroup setDeliveryRemark(String string) {
            this.deliveryRemark = string;
            return this;
        }

        @Generated
        public MerchantGroup setShipTime(LocalDateTime localDateTime) {
            this.shipTime = localDateTime;
            return this;
        }

        @Generated
        public MerchantGroup setReceiveTime(LocalDateTime localDateTime) {
            this.receiveTime = localDateTime;
            return this;
        }

        @Generated
        public MerchantGroup setFinishTime(LocalDateTime localDateTime) {
            this.finishTime = localDateTime;
            return this;
        }

        @Generated
        public MerchantGroup setItems(List<Item> list) {
            this.items = list;
            return this;
        }

        @Generated
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof MerchantGroup)) {
                return false;
            }
            MerchantGroup merchantGroup = (MerchantGroup)object;
            if (!merchantGroup.canEqual(this)) {
                return false;
            }
            Long l = this.getId();
            Long l2 = merchantGroup.getId();
            if (l == null ? l2 != null : !((Object)l).equals(l2)) {
                return false;
            }
            Long l3 = this.getMerchantId();
            Long l4 = merchantGroup.getMerchantId();
            if (l3 == null ? l4 != null : !((Object)l3).equals(l4)) {
                return false;
            }
            Long l5 = this.getShopId();
            Long l6 = merchantGroup.getShopId();
            if (l5 == null ? l6 != null : !((Object)l5).equals(l6)) {
                return false;
            }
            Long l7 = this.getGoodsAmount();
            Long l8 = merchantGroup.getGoodsAmount();
            if (l7 == null ? l8 != null : !((Object)l7).equals(l8)) {
                return false;
            }
            Long l9 = this.getPayAmount();
            Long l10 = merchantGroup.getPayAmount();
            if (l9 == null ? l10 != null : !((Object)l9).equals(l10)) {
                return false;
            }
            String string = this.getMerchantName();
            String string2 = merchantGroup.getMerchantName();
            if (string == null ? string2 != null : !string.equals(string2)) {
                return false;
            }
            String string3 = this.getShopName();
            String string4 = merchantGroup.getShopName();
            if (string3 == null ? string4 != null : !string3.equals(string4)) {
                return false;
            }
            String string5 = this.getStatus();
            String string6 = merchantGroup.getStatus();
            if (string5 == null ? string6 != null : !string5.equals(string6)) {
                return false;
            }
            String string7 = this.getShippingType();
            String string8 = merchantGroup.getShippingType();
            if (string7 == null ? string8 != null : !string7.equals(string8)) {
                return false;
            }
            String string9 = this.getLogisticsCompanyCode();
            String string10 = merchantGroup.getLogisticsCompanyCode();
            if (string9 == null ? string10 != null : !string9.equals(string10)) {
                return false;
            }
            String string11 = this.getLogisticsCompanyName();
            String string12 = merchantGroup.getLogisticsCompanyName();
            if (string11 == null ? string12 != null : !string11.equals(string12)) {
                return false;
            }
            String string13 = this.getTrackingNo();
            String string14 = merchantGroup.getTrackingNo();
            if (string13 == null ? string14 != null : !string13.equals(string14)) {
                return false;
            }
            String string15 = this.getDeliveryRemark();
            String string16 = merchantGroup.getDeliveryRemark();
            if (string15 == null ? string16 != null : !string15.equals(string16)) {
                return false;
            }
            LocalDateTime localDateTime = this.getShipTime();
            LocalDateTime localDateTime2 = merchantGroup.getShipTime();
            if (localDateTime == null ? localDateTime2 != null : !((Object)localDateTime).equals(localDateTime2)) {
                return false;
            }
            LocalDateTime localDateTime3 = this.getReceiveTime();
            LocalDateTime localDateTime4 = merchantGroup.getReceiveTime();
            if (localDateTime3 == null ? localDateTime4 != null : !((Object)localDateTime3).equals(localDateTime4)) {
                return false;
            }
            LocalDateTime localDateTime5 = this.getFinishTime();
            LocalDateTime localDateTime6 = merchantGroup.getFinishTime();
            if (localDateTime5 == null ? localDateTime6 != null : !((Object)localDateTime5).equals(localDateTime6)) {
                return false;
            }
            List<Item> list = this.getItems();
            List<Item> list2 = merchantGroup.getItems();
            return !(list == null ? list2 != null : !((Object)list).equals(list2));
        }

        @Generated
        protected boolean canEqual(Object object) {
            return object instanceof MerchantGroup;
        }

        @Generated
        public int hashCode() {
            int n = 1;
            Long l = this.getId();
            n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
            Long l2 = this.getMerchantId();
            n = n * 59 + (l2 == null ? 43 : ((Object)l2).hashCode());
            Long l3 = this.getShopId();
            n = n * 59 + (l3 == null ? 43 : ((Object)l3).hashCode());
            Long l4 = this.getGoodsAmount();
            n = n * 59 + (l4 == null ? 43 : ((Object)l4).hashCode());
            Long l5 = this.getPayAmount();
            n = n * 59 + (l5 == null ? 43 : ((Object)l5).hashCode());
            String string = this.getMerchantName();
            n = n * 59 + (string == null ? 43 : string.hashCode());
            String string2 = this.getShopName();
            n = n * 59 + (string2 == null ? 43 : string2.hashCode());
            String string3 = this.getStatus();
            n = n * 59 + (string3 == null ? 43 : string3.hashCode());
            String string4 = this.getShippingType();
            n = n * 59 + (string4 == null ? 43 : string4.hashCode());
            String string5 = this.getLogisticsCompanyCode();
            n = n * 59 + (string5 == null ? 43 : string5.hashCode());
            String string6 = this.getLogisticsCompanyName();
            n = n * 59 + (string6 == null ? 43 : string6.hashCode());
            String string7 = this.getTrackingNo();
            n = n * 59 + (string7 == null ? 43 : string7.hashCode());
            String string8 = this.getDeliveryRemark();
            n = n * 59 + (string8 == null ? 43 : string8.hashCode());
            LocalDateTime localDateTime = this.getShipTime();
            n = n * 59 + (localDateTime == null ? 43 : ((Object)localDateTime).hashCode());
            LocalDateTime localDateTime2 = this.getReceiveTime();
            n = n * 59 + (localDateTime2 == null ? 43 : ((Object)localDateTime2).hashCode());
            LocalDateTime localDateTime3 = this.getFinishTime();
            n = n * 59 + (localDateTime3 == null ? 43 : ((Object)localDateTime3).hashCode());
            List<Item> list = this.getItems();
            n = n * 59 + (list == null ? 43 : ((Object)list).hashCode());
            return n;
        }

        @Generated
        public String toString() {
            return "AppMarketplaceOrderRespVO.MerchantGroup(id=" + this.getId() + ", merchantId=" + this.getMerchantId() + ", shopId=" + this.getShopId() + ", merchantName=" + this.getMerchantName() + ", shopName=" + this.getShopName() + ", goodsAmount=" + this.getGoodsAmount() + ", payAmount=" + this.getPayAmount() + ", status=" + this.getStatus() + ", shippingType=" + this.getShippingType() + ", logisticsCompanyCode=" + this.getLogisticsCompanyCode() + ", logisticsCompanyName=" + this.getLogisticsCompanyName() + ", trackingNo=" + this.getTrackingNo() + ", deliveryRemark=" + this.getDeliveryRemark() + ", shipTime=" + String.valueOf(this.getShipTime()) + ", receiveTime=" + String.valueOf(this.getReceiveTime()) + ", finishTime=" + String.valueOf(this.getFinishTime()) + ", items=" + String.valueOf(this.getItems()) + ")";
        }
    }
}

