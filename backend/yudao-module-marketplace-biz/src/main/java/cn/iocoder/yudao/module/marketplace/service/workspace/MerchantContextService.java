package cn.iocoder.yudao.module.marketplace.service.workspace;
public interface MerchantContextService { Long getCurrentMerchantId(); Long getCurrentShopId(); void checkMerchantAccess(Long merchantId); void checkShopAccess(Long shopId); }
