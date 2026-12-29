package cn.iocoder.yudao.module.heritage.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.heritage.controller.admin.project.vo.HeritageProjectPageReqVO;
import cn.iocoder.yudao.module.heritage.controller.vo.HeritageCategoryRespVO;
import cn.iocoder.yudao.module.heritage.controller.vo.HeritageLevelRespVO;
import cn.iocoder.yudao.module.heritage.controller.vo.HeritageProjectRespVO;
import cn.iocoder.yudao.module.heritage.service.HeritageService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 非遗")
@RestController
// The RuoYi web layer adds /app-api automatically for controllers in the app package.
// Keep the controller mapping domain-relative so the public route is /app-api/heritage/**.
@RequestMapping("/heritage")
public class HeritageAppController {

    @Resource
    private HeritageService service;

    @PermitAll
    @GetMapping("/categories")
    public CommonResult<List<HeritageCategoryRespVO>> categories() {
        return success(service.getCategories());
    }

    @PermitAll
    @GetMapping("/levels")
    public CommonResult<List<HeritageLevelRespVO>> levels() {
        return success(service.getLevels());
    }

    @PermitAll
    @GetMapping("/project/page")
    public CommonResult<PageResult<HeritageProjectRespVO>> page(@ModelAttribute HeritageProjectPageReqVO reqVO) {
        return success(service.getProjectPage(reqVO));
    }

    @PermitAll
    @GetMapping("/project/get")
    public CommonResult<HeritageProjectRespVO> get(@RequestParam Long id) {
        return success(service.getProject(id));
    }
}
