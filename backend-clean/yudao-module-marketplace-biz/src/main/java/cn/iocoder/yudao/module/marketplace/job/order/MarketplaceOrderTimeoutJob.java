/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cn.iocoder.yudao.framework.quartz.core.handler.JobHandler
 *  jakarta.annotation.Resource
 *  org.springframework.scheduling.annotation.Scheduled
 *  org.springframework.stereotype.Component
 */
package cn.iocoder.yudao.module.marketplace.job.order;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.module.marketplace.service.order.MarketplaceOrderService;
import jakarta.annotation.Resource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MarketplaceOrderTimeoutJob
implements JobHandler {
    @Resource
    private MarketplaceOrderService orderService;

    public String execute(String string) {
        return String.format("Marketplace timed-out orders closed: %s", this.orderService.closeExpiredWaitPayOrders());
    }

    @Scheduled(cron="${marketplace.order.timeout-cron:0 0/1 * * * ?}")
    public void schedule() {
        this.execute("");
    }
}

