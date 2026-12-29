package cn.iocoder.yudao.module.inherit.controller.admin.inheritor;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorProjectRelationPageReqVO;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorProjectRelationRespVO;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorProjectRelationSaveReqVO;
import cn.iocoder.yudao.module.inherit.service.inheritor.InheritorProjectRelationService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/** Safe Admin surface: query/create/update only. */
@RestController @RequestMapping("/inherit/inheritor-project-relation")
public class InheritorProjectRelationController {
 @Resource private InheritorProjectRelationService service;
 @PostMapping("/create") @PreAuthorize("@ss.hasPermission('inherit:inheritor-project-relation:create')") public CommonResult<Long> create(@Valid @RequestBody InheritorProjectRelationSaveReqVO req){return success(service.createProjectRelation(req));}
 @PutMapping("/update") @PreAuthorize("@ss.hasPermission('inherit:inheritor-project-relation:update')") public CommonResult<Boolean> update(@Valid @RequestBody InheritorProjectRelationSaveReqVO req){service.updateProjectRelation(req);return success(true);}
 @GetMapping("/get") @PreAuthorize("@ss.hasPermission('inherit:inheritor-project-relation:query')") public CommonResult<InheritorProjectRelationRespVO> get(@RequestParam Long id){return success(BeanUtils.toBean(service.getProjectRelation(id),InheritorProjectRelationRespVO.class));}
 @GetMapping("/page") @PreAuthorize("@ss.hasPermission('inherit:inheritor-project-relation:query')") public CommonResult<PageResult<InheritorProjectRelationRespVO>> page(@Valid InheritorProjectRelationPageReqVO req){return success(BeanUtils.toBean(service.getProjectRelationPage(req),InheritorProjectRelationRespVO.class));}
}
