package cn.iocoder.yudao.module.marketplace.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.marketplace.dal.dataobject.MarketplaceMerchantInheritorDO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface MarketplaceMerchantInheritorMapper extends BaseMapperX<MarketplaceMerchantInheritorDO> {
    default MarketplaceMerchantInheritorDO selectByMerchantIdAndInheritorId(Long merchantId, Long inheritorId) {
        return selectOne(MarketplaceMerchantInheritorDO::getMerchantId, merchantId,
                MarketplaceMerchantInheritorDO::getInheritorId, inheritorId);
    }
    default List<MarketplaceMerchantInheritorDO> selectListByMerchantId(Long merchantId) {
        return selectList(MarketplaceMerchantInheritorDO::getMerchantId, merchantId);
    }
    default List<MarketplaceMerchantInheritorDO> selectListByInheritorId(Long inheritorId) {
        return selectList(MarketplaceMerchantInheritorDO::getInheritorId, inheritorId);
    }
}
