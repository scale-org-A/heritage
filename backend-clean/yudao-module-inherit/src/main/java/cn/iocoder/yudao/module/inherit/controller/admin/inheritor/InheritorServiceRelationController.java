package cn.iocoder.yudao.module.inherit.controller.admin.inheritor;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.*;
import cn.iocoder.yudao.module.inherit.service.inheritor.InheritorServiceRelationService;
import jakarta.annotation.Resource; import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
/** Safe Admin surface: query/create/update only. */
@RestController @RequestMapping("/inherit/inheritor-service-relation") public class InheritorServiceRelationController {
 @Resource private InheritorServiceRelationService service;
 @PostMapping("/create") @PreAuthorize("@ss.hasPermission('inherit:inheritor-service-relation:create')") public CommonResult<Long> create(@Valid @RequestBody InheritorServiceRelationSaveReqVO req){return success(service.createServiceRelation(req));}
 @PutMapping("/update") @PreAuthorize("@ss.hasPermission('inherit:inheritor-service-relation:update')") public CommonResult<Boolean> update(@Valid @RequestBody InheritorServiceRelationSaveReqVO req){service.updateServiceRelation(req);return success(true);}
 @GetMapping("/get") @PreAuthorize("@ss.hasPermission('inherit:inheritor-service-relation:query')") public CommonResult<InheritorServiceRelationRespVO> get(@RequestParam Long id){return success(BeanUtils.toBean(service.getServiceRelation(id),InheritorServiceRelationRespVO.class));}
 @GetMapping("/page") @PreAuthorize("@ss.hasPermission('inherit:inheritor-service-relation:query')") public CommonResult<PageResult<InheritorServiceRelationRespVO>> page(@Valid InheritorServiceRelationPageReqVO req){return success(BeanUtils.toBean(service.getServiceRelationPage(req),InheritorServiceRelationRespVO.class));}
}
