package cn.iocoder.yudao.module.marketplace.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode MERCHANT_NOT_EXISTS = new ErrorCode(1_020_000_001, "商户不存在");
    ErrorCode MERCHANT_NO_DUPLICATE = new ErrorCode(1_020_000_002, "商户编号已存在");
    ErrorCode MERCHANT_HAS_SHOP = new ErrorCode(1_020_000_003, "商户存在店铺，不能删除");
    ErrorCode SHOP_NOT_EXISTS = new ErrorCode(1_020_001_001, "店铺不存在");
    ErrorCode SHOP_NO_DUPLICATE = new ErrorCode(1_020_001_002, "店铺编号已存在");
    ErrorCode SHOP_ACTIVE_DUPLICATE = new ErrorCode(1_020_001_003, "一期一个商户只能有一个启用店铺");
    ErrorCode SHOP_HAS_PRODUCT = new ErrorCode(1_020_001_004, "店铺存在商品经营关系，不能删除");
    ErrorCode MERCHANT_INHERITOR_RELATION_NOT_EXISTS = new ErrorCode(1_020_002_001, "商户传承人关系不存在");
    ErrorCode MERCHANT_INHERITOR_RELATION_DUPLICATE = new ErrorCode(1_020_002_002, "商户传承人关系已存在");
    ErrorCode PRODUCT_RELATION_NOT_EXISTS = new ErrorCode(1_020_003_001, "商品经营关系不存在");
    ErrorCode PRODUCT_RELATION_DUPLICATE = new ErrorCode(1_020_003_002, "该商品已有启用中的经营主体");
    ErrorCode PRODUCT_NOT_SALEABLE = new ErrorCode(1_020_003_003, "商品不存在或未上架");
    ErrorCode SHOP_MERCHANT_MISMATCH = new ErrorCode(1_020_003_004, "店铺不属于指定商户");
    ErrorCode ORDER_CART_INVALID = new ErrorCode(1_020_004_001, "购物车商品不存在、未选中或不属于当前用户");
    ErrorCode ORDER_PRODUCT_RELATION_INVALID = new ErrorCode(1_020_004_002, "商品没有唯一有效的经营商户关系");
    ErrorCode ORDER_NOT_EXISTS = new ErrorCode(1_020_004_003, "订单不存在");
    ErrorCode ORDER_STATUS_INVALID = new ErrorCode(1_020_004_004, "订单状态不允许当前操作");
    ErrorCode ORDER_REQUEST_ID_REQUIRED = new ErrorCode(1_020_004_005, "创建订单必须提供 requestId");
    ErrorCode ORDER_AMOUNT_OVERFLOW = new ErrorCode(1_020_004_006, "订单金额超出允许范围");
    ErrorCode ORDER_IDEMPOTENCY_CONFLICT = new ErrorCode(1_020_004_007, "requestId 已被不同的订单请求使用");
    ErrorCode ORDER_PAY_AMOUNT_INVALID = new ErrorCode(1_020_004_008, "订单支付金额无效或超出支付模块范围");
    ErrorCode ORDER_PAY_AMOUNT_MISMATCH = new ErrorCode(1_020_004_009, "支付金额与订单应付金额不一致");
    ErrorCode ORDER_PAY_REFERENCE_INVALID = new ErrorCode(1_020_004_010, "支付单与平台订单不匹配");
    ErrorCode ORDER_PAY_NOT_SUCCESS = new ErrorCode(1_020_004_011, "支付单尚未支付成功");
    ErrorCode MERCHANT_ORDER_NOT_EXISTS = new ErrorCode(1_020_004_012, "商户履约订单不存在");
    ErrorCode ORDER_SHIPPING_TYPE_INVALID = new ErrorCode(1_020_004_013, "发货方式无效");
    ErrorCode ORDER_EXPRESS_INFORMATION_REQUIRED = new ErrorCode(1_020_004_014, "快递发货必须提供物流公司和运单号");
    ErrorCode AFTER_SALE_NOT_EXISTS = new ErrorCode(1_020_005_001, "After-sale request does not exist");
    ErrorCode AFTER_SALE_STATUS_INVALID = new ErrorCode(1_020_005_002, "After-sale status does not allow this operation");
    ErrorCode AFTER_SALE_ITEM_INVALID = new ErrorCode(1_020_005_003, "Order item is not eligible for after-sale");
    ErrorCode AFTER_SALE_QUANTITY_INVALID = new ErrorCode(1_020_005_004, "After-sale quantity exceeds the remaining quantity");
    ErrorCode AFTER_SALE_DUPLICATE_REQUEST = new ErrorCode(1_020_005_005, "After-sale request has already been processed");
    ErrorCode AFTER_SALE_REFUND_NOT_READY = new ErrorCode(1_020_005_006, "After-sale refund is not ready");
    ErrorCode FINANCE_MERCHANT_NOT_EXISTS = new ErrorCode(1_020_006_001, "Merchant finance subject does not exist");
    ErrorCode FINANCE_WITHDRAW_AMOUNT_INVALID = new ErrorCode(1_020_006_002, "Withdraw amount is invalid");
    ErrorCode FINANCE_BALANCE_NOT_ENOUGH = new ErrorCode(1_020_006_003, "Available balance is insufficient");
    ErrorCode FINANCE_WITHDRAW_NOT_EXISTS = new ErrorCode(1_020_006_004, "Withdraw request does not exist");
    ErrorCode FINANCE_WITHDRAW_STATUS_INVALID = new ErrorCode(1_020_006_005, "Withdraw status is invalid");
    ErrorCode MERCHANT_WORKSPACE_RELATION_NOT_EXISTS = new ErrorCode(1_020_007_001, "No enabled merchant workspace relation exists for the current inheritor");
    ErrorCode MERCHANT_WORKSPACE_ACCESS_DENIED = new ErrorCode(1_020_007_002, "Merchant workspace access denied");
    ErrorCode INHERITOR_API_INTEGRATION_PENDING = new ErrorCode(1_020_007_003, "Inheritor API integration is pending");
}
