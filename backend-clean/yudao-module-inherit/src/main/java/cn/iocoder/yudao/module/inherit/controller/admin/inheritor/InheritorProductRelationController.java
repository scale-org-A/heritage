package cn.iocoder.yudao.module.inherit.controller.admin.inheritor;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.*;
import cn.iocoder.yudao.module.inherit.service.inheritor.InheritorProductRelationService;
import jakarta.annotation.Resource; import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
/** Safe Admin surface: query/create/update only. */
@RestController @RequestMapping("/inherit/inheritor-product-relation") public class InheritorProductRelationController {
 @Resource private InheritorProductRelationService service;
 @PostMapping("/create") @PreAuthorize("@ss.hasPermission('inherit:inheritor-product-relation:create')") public CommonResult<Long> create(@Valid @RequestBody InheritorProductRelationSaveReqVO req){return success(service.createProductRelation(req));}
 @PutMapping("/update") @PreAuthorize("@ss.hasPermission('inherit:inheritor-product-relation:update')") public CommonResult<Boolean> update(@Valid @RequestBody InheritorProductRelationSaveReqVO req){service.updateProductRelation(req);return success(true);}
 @GetMapping("/get") @PreAuthorize("@ss.hasPermission('inherit:inheritor-product-relation:query')") public CommonResult<InheritorProductRelationRespVO> get(@RequestParam Long id){return success(BeanUtils.toBean(service.getProductRelation(id),InheritorProductRelationRespVO.class));}
 @GetMapping("/page") @PreAuthorize("@ss.hasPermission('inherit:inheritor-product-relation:query')") public CommonResult<PageResult<InheritorProductRelationRespVO>> page(@Valid InheritorProductRelationPageReqVO req){return success(BeanUtils.toBean(service.getProductRelationPage(req),InheritorProductRelationRespVO.class));}
}
