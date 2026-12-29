package cn.iocoder.yudao.module.marketplace.service.workspace;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.*;
import cn.iocoder.yudao.module.marketplace.dal.mysql.*;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.marketplace.enums.ErrorCodeConstants.*;

@Service public class MerchantContextServiceImpl implements MerchantContextService {
 @Resource private InheritorIdentityAdapter inheritorIdentityAdapter; @Resource private MarketplaceMerchantInheritorMapper relationMapper; @Resource private MarketplaceShopMapper shopMapper;
 @Override public Long getCurrentMerchantId(){Long inheritorId=inheritorIdentityAdapter.getInheritorIdByMemberId(cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId());return relationMapper.selectListByInheritorId(inheritorId).stream().filter(x->CommonStatusEnum.ENABLE.getStatus().equals(x.getStatus())).map(MarketplaceMerchantInheritorDO::getMerchantId).findFirst().orElseThrow(()->exception(MERCHANT_WORKSPACE_RELATION_NOT_EXISTS));}
 @Override public Long getCurrentShopId(){Long merchantId=getCurrentMerchantId();return shopMapper.selectListByMerchantId(merchantId).stream().filter(x->CommonStatusEnum.ENABLE.getStatus().equals(x.getStatus())).map(MarketplaceShopDO::getId).findFirst().orElseThrow(()->exception(MERCHANT_WORKSPACE_RELATION_NOT_EXISTS));}
 @Override public void checkMerchantAccess(Long merchantId){if(!getCurrentMerchantId().equals(merchantId))throw exception(MERCHANT_WORKSPACE_ACCESS_DENIED);}
 @Override public void checkShopAccess(Long shopId){MarketplaceShopDO shop=shopMapper.selectById(shopId);if(shop==null)throw exception(MERCHANT_WORKSPACE_ACCESS_DENIED);checkMerchantAccess(shop.getMerchantId());}
}
