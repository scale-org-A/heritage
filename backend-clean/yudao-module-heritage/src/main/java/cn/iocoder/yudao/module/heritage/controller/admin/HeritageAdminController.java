package cn.iocoder.yudao.module.heritage.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.heritage.controller.admin.vo.ProductSystemSpuCreateReqVO;
import cn.iocoder.yudao.module.heritage.controller.admin.vo.ProductSystemSpuPageReqVO;
import cn.iocoder.yudao.module.heritage.controller.admin.vo.ProductSystemSpuRespVO;
import cn.iocoder.yudao.module.heritage.controller.admin.vo.ProductSystemSpuUpdateReqVO;
import cn.iocoder.yudao.module.heritage.controller.admin.vo.ServiceScheduleCreateReqVO;
import cn.iocoder.yudao.module.heritage.controller.admin.vo.ServiceScheduleUpdateReqVO;
import cn.iocoder.yudao.module.heritage.dal.dataobject.HeritageServiceDO;
import cn.iocoder.yudao.module.heritage.dal.dataobject.ProductSystemDO;
import cn.iocoder.yudao.module.heritage.dal.dataobject.ServiceScheduleDO;
import cn.iocoder.yudao.module.heritage.dal.mysql.HeritageServiceMapper;
import cn.iocoder.yudao.module.heritage.dal.mysql.ProductSystemMapper;
import cn.iocoder.yudao.module.heritage.service.HeritageEcosystemService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 管理后台 - 非遗生态能力。
 * 删除端点在关联引用完成审计前不注册给运营后台。
 */
@RestController
@RequestMapping("/heritage")
public class HeritageAdminController {

    @Resource
    private ProductSystemMapper productSystemMapper;
    @Resource
    private HeritageServiceMapper serviceMapper;
    @Resource
    private HeritageEcosystemService heritageService;

    @GetMapping("/product-system/page")
    @PreAuthorize("@ss.hasPermission('heritage:product-system:query')")
    public CommonResult<List<ProductSystemDO>> productSystemPage() {
        return success(productSystemMapper.selectList(null));
    }

    @GetMapping("/product-system/list")
    @PreAuthorize("@ss.hasPermission('heritage:product-system:query')")
    public CommonResult<List<ProductSystemDO>> productSystemList() {
        return success(productSystemMapper.selectEnabled());
    }

    @GetMapping("/service/page")
    @PreAuthorize("@ss.hasPermission('heritage:service:query')")
    public CommonResult<List<HeritageServiceDO>> servicePage() {
        return success(serviceMapper.selectList(null));
    }

    @PutMapping("/service/status")
    @PreAuthorize("@ss.hasPermission('heritage:service:update')")
    public CommonResult<Boolean> updateServiceStatus(@RequestParam Long id, @RequestParam Integer status) {
        heritageService.updateServiceStatus(id, status);
        return success(true);
    }

    @GetMapping("/schedule/page")
    @PreAuthorize("@ss.hasPermission('heritage:schedule:query')")
    public CommonResult<List<ServiceScheduleDO>> schedulePage(@RequestParam Long serviceId) {
        return success(heritageService.adminSchedules(serviceId));
    }

    @GetMapping("/service-schedule/list")
    @PreAuthorize("@ss.hasPermission('heritage:schedule:query')")
    public CommonResult<List<ServiceScheduleDO>> scheduleList(@RequestParam Long serviceId) {
        return success(heritageService.adminSchedules(serviceId));
    }

    @PostMapping("/service-schedule/create")
    @PreAuthorize("@ss.hasPermission('heritage:schedule:create')")
    public CommonResult<Long> createSchedule(@RequestBody @Valid ServiceScheduleCreateReqVO req) {
        return success(heritageService.createSchedule(req));
    }

    @PutMapping("/service-schedule/update")
    @PreAuthorize("@ss.hasPermission('heritage:schedule:update')")
    public CommonResult<Boolean> updateSchedule(@RequestBody @Valid ServiceScheduleUpdateReqVO req) {
        heritageService.updateSchedule(req);
        return success(true);
    }

    @GetMapping("/product-system-spu/page")
    @PreAuthorize("@ss.hasPermission('heritage:product-system-spu:query')")
    public CommonResult<PageResult<ProductSystemSpuRespVO>> relationPage(@Valid ProductSystemSpuPageReqVO req) {
        return success(heritageService.relationPage(req));
    }

    @PostMapping("/product-system-spu/create")
    @PreAuthorize("@ss.hasPermission('heritage:product-system-spu:create')")
    public CommonResult<Long> createRelation(@RequestBody @Valid ProductSystemSpuCreateReqVO req) {
        return success(heritageService.createRelation(req));
    }

    @PutMapping("/product-system-spu/update")
    @PreAuthorize("@ss.hasPermission('heritage:product-system-spu:update')")
    public CommonResult<Boolean> updateRelation(@RequestBody @Valid ProductSystemSpuUpdateReqVO req) {
        heritageService.updateRelation(req);
        return success(true);
    }
}
