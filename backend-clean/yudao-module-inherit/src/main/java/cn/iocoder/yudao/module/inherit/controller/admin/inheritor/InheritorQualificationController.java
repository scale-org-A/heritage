package cn.iocoder.yudao.module.inherit.controller.admin.inheritor;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorQualificationPageReqVO;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorQualificationRespVO;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorQualificationSaveReqVO;
import cn.iocoder.yudao.module.inherit.dal.dataobject.inheritor.InheritorQualificationDO;
import cn.iocoder.yudao.module.inherit.service.inheritor.InheritorQualificationService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/** Safe Admin surface: query/create/update only. */
@RestController @RequestMapping("/inherit/inheritor-qualification")
public class InheritorQualificationController {
 @Resource private InheritorQualificationService service;
 @PostMapping("/create") @PreAuthorize("@ss.hasPermission('inherit:inheritor-qualification:create')")
 public CommonResult<Long> create(@Valid @RequestBody InheritorQualificationSaveReqVO req){return success(service.createQualification(req));}
 @PutMapping("/update") @PreAuthorize("@ss.hasPermission('inherit:inheritor-qualification:update')")
 public CommonResult<Boolean> update(@Valid @RequestBody InheritorQualificationSaveReqVO req){service.updateQualification(req);return success(true);}
 @GetMapping("/get") @PreAuthorize("@ss.hasPermission('inherit:inheritor-qualification:query')")
 public CommonResult<InheritorQualificationRespVO> get(@RequestParam Long id){return success(BeanUtils.toBean(service.getQualification(id),InheritorQualificationRespVO.class));}
 @GetMapping("/page") @PreAuthorize("@ss.hasPermission('inherit:inheritor-qualification:query')")
 public CommonResult<PageResult<InheritorQualificationRespVO>> page(@Valid InheritorQualificationPageReqVO req){return success(BeanUtils.toBean(service.getQualificationPage(req),InheritorQualificationRespVO.class));}
}
