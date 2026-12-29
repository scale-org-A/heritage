package cn.iocoder.yudao.module.marketplace.job.order;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.module.marketplace.service.order.MarketplaceOrderService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.Scheduled;

/** Closes only expired Marketplace WAIT_PAY orders; it never delegates to Mall Trade. */
@Component
public class MarketplaceOrderTimeoutJob implements JobHandler {
    @Resource private MarketplaceOrderService orderService;

    @Override
    public String execute(String param) {
        return String.format("Marketplace timed-out orders closed: %s", orderService.closeExpiredWaitPayOrders());
    }

    /**
     * Local uses Spring scheduling because the current database intentionally has no QRTZ_* tables.
     * The same JobHandler can be registered in infra_job when the shared Quartz storage is introduced.
     */
    @Scheduled(cron = "${marketplace.order.timeout-cron:0 0/1 * * * ?}")
    public void schedule() {
        execute("");
    }
}
