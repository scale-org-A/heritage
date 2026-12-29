package cn.iocoder.yudao.module.marketplace.controller.admin.order;

import cn.iocoder.yudao.framework.common.pojo.*;
import cn.iocoder.yudao.module.marketplace.controller.admin.order.vo.MarketplaceOrderPageReqVO;
import cn.iocoder.yudao.module.marketplace.controller.admin.order.vo.MarketplaceMerchantOrderShipReqVO;
import cn.iocoder.yudao.module.marketplace.controller.app.order.vo.AppMarketplaceOrderRespVO;
import cn.iocoder.yudao.module.marketplace.service.order.MarketplaceOrderService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@RestController @RequestMapping("/marketplace/order") @Validated
public class MarketplaceOrderAdminController {
    @Resource private MarketplaceOrderService service;
    @GetMapping("/get") @PreAuthorize("@ss.hasPermission('marketplace:order:query')") public CommonResult<AppMarketplaceOrderRespVO> get(@RequestParam Long id) { return success(service.adminGet(id)); }
    @GetMapping("/page") @PreAuthorize("@ss.hasPermission('marketplace:order:query')") public CommonResult<PageResult<AppMarketplaceOrderRespVO>> page(@Valid MarketplaceOrderPageReqVO req) { return success(service.adminPage(req.getMemberId(), req)); }
    @PutMapping("/merchant/ship") @PreAuthorize("@ss.hasPermission('marketplace:order:update')") public CommonResult<Boolean> ship(@Valid @RequestBody MarketplaceMerchantOrderShipReqVO req) { service.ship(req.getMerchantOrderId(), req); return success(true); }
}
