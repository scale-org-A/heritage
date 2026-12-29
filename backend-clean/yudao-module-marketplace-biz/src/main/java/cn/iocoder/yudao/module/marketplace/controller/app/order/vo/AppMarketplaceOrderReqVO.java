package cn.iocoder.yudao.module.marketplace.controller.app.order.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Marketplace order preview/create input. It supports either selected cart items or a direct SKU purchase.
 */
public class AppMarketplaceOrderReqVO {

    private List<Long> cartItemIds;

    @Positive
    private Long skuId;

    @Positive
    private Integer count;

    @NotNull
    private Long addressId;

    @Size(max = 64)
    private String requestId;

    @Size(max = 200)
    private String userRemark;

    /**
     * Cart mode requires cartItemIds. Buy-now mode requires skuId and count. Mixing the two is rejected.
     */
    @AssertTrue(message = "cartItemIds 与 skuId/count 必须且只能提供一种购买来源")
    @JsonIgnore
    public boolean isValidPurchaseSource() {
        boolean cart = cartItemIds != null && !cartItemIds.isEmpty();
        boolean buyNowFieldPresent = skuId != null || count != null;
        boolean buyNow = skuId != null && count != null;
        return cart != buyNowFieldPresent && (!buyNowFieldPresent || buyNow);
    }

    public List<Long> getCartItemIds() { return cartItemIds; }
    public AppMarketplaceOrderReqVO setCartItemIds(List<Long> cartItemIds) { this.cartItemIds = cartItemIds; return this; }
    public Long getSkuId() { return skuId; }
    public AppMarketplaceOrderReqVO setSkuId(Long skuId) { this.skuId = skuId; return this; }
    public Integer getCount() { return count; }
    public AppMarketplaceOrderReqVO setCount(Integer count) { this.count = count; return this; }
    public Long getAddressId() { return addressId; }
    public AppMarketplaceOrderReqVO setAddressId(Long addressId) { this.addressId = addressId; return this; }
    public String getRequestId() { return requestId; }
    public AppMarketplaceOrderReqVO setRequestId(String requestId) { this.requestId = requestId; return this; }
    public String getUserRemark() { return userRemark; }
    public AppMarketplaceOrderReqVO setUserRemark(String userRemark) { this.userRemark = userRemark; return this; }
}
