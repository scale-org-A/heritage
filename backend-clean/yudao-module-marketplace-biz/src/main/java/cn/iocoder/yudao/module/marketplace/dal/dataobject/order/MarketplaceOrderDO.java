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

@TableName(value="marketplace_order")
public class MarketplaceOrderDO
extends BaseDO {
    @TableId
    private Long id;
    private String orderNo;
    private Long memberId;
    private String orderType;
    private String status;
    private Long totalAmount;
    private Long discountAmount;
    private Long deliveryAmount;
    private Long payAmount;
    private Long payOrderId;
    private String receiverName;
    private String receiverMobile;
    private Integer receiverAreaId;
    private String receiverDetailAddress;
    private String userRemark;
    private String cancelReason;
    private LocalDateTime cancelTime;
    private LocalDateTime payTime;
    private LocalDateTime finishTime;
    private String requestKey;
    private String requestHash;
    private Integer version;

    @Generated
    public MarketplaceOrderDO() {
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
    public Long getMemberId() {
        return this.memberId;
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
    public Long getTotalAmount() {
        return this.totalAmount;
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
    public String getUserRemark() {
        return this.userRemark;
    }

    @Generated
    public String getCancelReason() {
        return this.cancelReason;
    }

    @Generated
    public LocalDateTime getCancelTime() {
        return this.cancelTime;
    }

    @Generated
    public LocalDateTime getPayTime() {
        return this.payTime;
    }

    @Generated
    public LocalDateTime getFinishTime() {
        return this.finishTime;
    }

    @Generated
    public String getRequestKey() {
        return this.requestKey;
    }

    @Generated
    public String getRequestHash() {
        return this.requestHash;
    }

    @Generated
    public Integer getVersion() {
        return this.version;
    }

    @Generated
    public MarketplaceOrderDO setId(Long l) {
        this.id = l;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setOrderNo(String string) {
        this.orderNo = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setMemberId(Long l) {
        this.memberId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setOrderType(String string) {
        this.orderType = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setStatus(String string) {
        this.status = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setTotalAmount(Long l) {
        this.totalAmount = l;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setDiscountAmount(Long l) {
        this.discountAmount = l;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setDeliveryAmount(Long l) {
        this.deliveryAmount = l;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setPayAmount(Long l) {
        this.payAmount = l;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setPayOrderId(Long l) {
        this.payOrderId = l;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setReceiverName(String string) {
        this.receiverName = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setReceiverMobile(String string) {
        this.receiverMobile = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setReceiverAreaId(Integer n) {
        this.receiverAreaId = n;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setReceiverDetailAddress(String string) {
        this.receiverDetailAddress = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setUserRemark(String string) {
        this.userRemark = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setCancelReason(String string) {
        this.cancelReason = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setCancelTime(LocalDateTime localDateTime) {
        this.cancelTime = localDateTime;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setPayTime(LocalDateTime localDateTime) {
        this.payTime = localDateTime;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setFinishTime(LocalDateTime localDateTime) {
        this.finishTime = localDateTime;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setRequestKey(String string) {
        this.requestKey = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setRequestHash(String string) {
        this.requestHash = string;
        return this;
    }

    @Generated
    public MarketplaceOrderDO setVersion(Integer n) {
        this.version = n;
        return this;
    }

    @Generated
    public String toString() {
        return "MarketplaceOrderDO(super=" + super.toString() + ", id=" + this.getId() + ", orderNo=" + this.getOrderNo() + ", memberId=" + this.getMemberId() + ", orderType=" + this.getOrderType() + ", status=" + this.getStatus() + ", totalAmount=" + this.getTotalAmount() + ", discountAmount=" + this.getDiscountAmount() + ", deliveryAmount=" + this.getDeliveryAmount() + ", payAmount=" + this.getPayAmount() + ", payOrderId=" + this.getPayOrderId() + ", receiverName=" + this.getReceiverName() + ", receiverMobile=" + this.getReceiverMobile() + ", receiverAreaId=" + this.getReceiverAreaId() + ", receiverDetailAddress=" + this.getReceiverDetailAddress() + ", userRemark=" + this.getUserRemark() + ", cancelReason=" + this.getCancelReason() + ", cancelTime=" + String.valueOf(this.getCancelTime()) + ", payTime=" + String.valueOf(this.getPayTime()) + ", finishTime=" + String.valueOf(this.getFinishTime()) + ", requestKey=" + this.getRequestKey() + ", requestHash=" + this.getRequestHash() + ", version=" + this.getVersion() + ")";
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MarketplaceOrderDO)) {
            return false;
        }
        MarketplaceOrderDO marketplaceOrderDO = (MarketplaceOrderDO)((Object)object);
        if (!marketplaceOrderDO.canEqual((Object)this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        Long l = this.getId();
        Long l2 = marketplaceOrderDO.getId();
        if (l == null ? l2 != null : !((Object)l).equals(l2)) {
            return false;
        }
        Long l3 = this.getMemberId();
        Long l4 = marketplaceOrderDO.getMemberId();
        if (l3 == null ? l4 != null : !((Object)l3).equals(l4)) {
            return false;
        }
        Long l5 = this.getTotalAmount();
        Long l6 = marketplaceOrderDO.getTotalAmount();
        if (l5 == null ? l6 != null : !((Object)l5).equals(l6)) {
            return false;
        }
        Long l7 = this.getDiscountAmount();
        Long l8 = marketplaceOrderDO.getDiscountAmount();
        if (l7 == null ? l8 != null : !((Object)l7).equals(l8)) {
            return false;
        }
        Long l9 = this.getDeliveryAmount();
        Long l10 = marketplaceOrderDO.getDeliveryAmount();
        if (l9 == null ? l10 != null : !((Object)l9).equals(l10)) {
            return false;
        }
        Long l11 = this.getPayAmount();
        Long l12 = marketplaceOrderDO.getPayAmount();
        if (l11 == null ? l12 != null : !((Object)l11).equals(l12)) {
            return false;
        }
        Long l13 = this.getPayOrderId();
        Long l14 = marketplaceOrderDO.getPayOrderId();
        if (l13 == null ? l14 != null : !((Object)l13).equals(l14)) {
            return false;
        }
        Integer n = this.getReceiverAreaId();
        Integer n2 = marketplaceOrderDO.getReceiverAreaId();
        if (n == null ? n2 != null : !((Object)n).equals(n2)) {
            return false;
        }
        Integer n3 = this.getVersion();
        Integer n4 = marketplaceOrderDO.getVersion();
        if (n3 == null ? n4 != null : !((Object)n3).equals(n4)) {
            return false;
        }
        String string = this.getOrderNo();
        String string2 = marketplaceOrderDO.getOrderNo();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getOrderType();
        String string4 = marketplaceOrderDO.getOrderType();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getStatus();
        String string6 = marketplaceOrderDO.getStatus();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        String string7 = this.getReceiverName();
        String string8 = marketplaceOrderDO.getReceiverName();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        String string9 = this.getReceiverMobile();
        String string10 = marketplaceOrderDO.getReceiverMobile();
        if (string9 == null ? string10 != null : !string9.equals(string10)) {
            return false;
        }
        String string11 = this.getReceiverDetailAddress();
        String string12 = marketplaceOrderDO.getReceiverDetailAddress();
        if (string11 == null ? string12 != null : !string11.equals(string12)) {
            return false;
        }
        String string13 = this.getUserRemark();
        String string14 = marketplaceOrderDO.getUserRemark();
        if (string13 == null ? string14 != null : !string13.equals(string14)) {
            return false;
        }
        String string15 = this.getCancelReason();
        String string16 = marketplaceOrderDO.getCancelReason();
        if (string15 == null ? string16 != null : !string15.equals(string16)) {
            return false;
        }
        LocalDateTime localDateTime = this.getCancelTime();
        LocalDateTime localDateTime2 = marketplaceOrderDO.getCancelTime();
        if (localDateTime == null ? localDateTime2 != null : !((Object)localDateTime).equals(localDateTime2)) {
            return false;
        }
        LocalDateTime localDateTime3 = this.getPayTime();
        LocalDateTime localDateTime4 = marketplaceOrderDO.getPayTime();
        if (localDateTime3 == null ? localDateTime4 != null : !((Object)localDateTime3).equals(localDateTime4)) {
            return false;
        }
        LocalDateTime localDateTime5 = this.getFinishTime();
        LocalDateTime localDateTime6 = marketplaceOrderDO.getFinishTime();
        if (localDateTime5 == null ? localDateTime6 != null : !((Object)localDateTime5).equals(localDateTime6)) {
            return false;
        }
        String string17 = this.getRequestKey();
        String string18 = marketplaceOrderDO.getRequestKey();
        if (string17 == null ? string18 != null : !string17.equals(string18)) {
            return false;
        }
        String string19 = this.getRequestHash();
        String string20 = marketplaceOrderDO.getRequestHash();
        return !(string19 == null ? string20 != null : !string19.equals(string20));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof MarketplaceOrderDO;
    }

    @Generated
    public int hashCode() {
        int n = super.hashCode();
        Long l = this.getId();
        n = n * 59 + (l == null ? 43 : ((Object)l).hashCode());
        Long l2 = this.getMemberId();
        n = n * 59 + (l2 == null ? 43 : ((Object)l2).hashCode());
        Long l3 = this.getTotalAmount();
        n = n * 59 + (l3 == null ? 43 : ((Object)l3).hashCode());
        Long l4 = this.getDiscountAmount();
        n = n * 59 + (l4 == null ? 43 : ((Object)l4).hashCode());
        Long l5 = this.getDeliveryAmount();
        n = n * 59 + (l5 == null ? 43 : ((Object)l5).hashCode());
        Long l6 = this.getPayAmount();
        n = n * 59 + (l6 == null ? 43 : ((Object)l6).hashCode());
        Long l7 = this.getPayOrderId();
        n = n * 59 + (l7 == null ? 43 : ((Object)l7).hashCode());
        Integer n2 = this.getReceiverAreaId();
        n = n * 59 + (n2 == null ? 43 : ((Object)n2).hashCode());
        Integer n3 = this.getVersion();
        n = n * 59 + (n3 == null ? 43 : ((Object)n3).hashCode());
        String string = this.getOrderNo();
        n = n * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getOrderType();
        n = n * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getStatus();
        n = n * 59 + (string3 == null ? 43 : string3.hashCode());
        String string4 = this.getReceiverName();
        n = n * 59 + (string4 == null ? 43 : string4.hashCode());
        String string5 = this.getReceiverMobile();
        n = n * 59 + (string5 == null ? 43 : string5.hashCode());
        String string6 = this.getReceiverDetailAddress();
        n = n * 59 + (string6 == null ? 43 : string6.hashCode());
        String string7 = this.getUserRemark();
        n = n * 59 + (string7 == null ? 43 : string7.hashCode());
        String string8 = this.getCancelReason();
        n = n * 59 + (string8 == null ? 43 : string8.hashCode());
        LocalDateTime localDateTime = this.getCancelTime();
        n = n * 59 + (localDateTime == null ? 43 : ((Object)localDateTime).hashCode());
        LocalDateTime localDateTime2 = this.getPayTime();
        n = n * 59 + (localDateTime2 == null ? 43 : ((Object)localDateTime2).hashCode());
        LocalDateTime localDateTime3 = this.getFinishTime();
        n = n * 59 + (localDateTime3 == null ? 43 : ((Object)localDateTime3).hashCode());
        String string9 = this.getRequestKey();
        n = n * 59 + (string9 == null ? 43 : string9.hashCode());
        String string10 = this.getRequestHash();
        n = n * 59 + (string10 == null ? 43 : string10.hashCode());
        return n;
    }
}

