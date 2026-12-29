package cn.iocoder.yudao.module.marketplace.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "marketplace.order")
@Data
public class MarketplaceOrderProperties {
    private int payTimeoutMinutes = 30;
    private int timeoutBatchSize = 100;
}
