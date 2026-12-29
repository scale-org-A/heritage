package cn.iocoder.yudao.module.inherit.controller.admin.inheritor;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorWorkPageReqVO;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorWorkRespVO;
import cn.iocoder.yudao.module.inherit.controller.admin.inheritor.vo.InheritorWorkSaveReqVO;
import cn.iocoder.yudao.module.inherit.service.inheritor.InheritorWorkService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/** Safe Admin surface: query/create/update only. */
@RestController @RequestMapping("/inherit/inheritor-work")
public class InheritorWorkController {
 @Resource private InheritorWorkService service;
 @PostMapping("/create") @PreAuthorize("@ss.hasPermission('inherit:inheritor-work:create')") public CommonResult<Long> create(@Valid @RequestBody InheritorWorkSaveReqVO req){return success(service.createWork(req));}
 @PutMapping("/update") @PreAuthorize("@ss.hasPermission('inherit:inheritor-work:update')") public CommonResult<Boolean> update(@Valid @RequestBody InheritorWorkSaveReqVO req){service.updateWork(req);return success(true);}
 @GetMapping("/get") @PreAuthorize("@ss.hasPermission('inherit:inheritor-work:query')") public CommonResult<InheritorWorkRespVO> get(@RequestParam Long id){return success(BeanUtils.toBean(service.getWork(id),InheritorWorkRespVO.class));}
 @GetMapping("/page") @PreAuthorize("@ss.hasPermission('inherit:inheritor-work:query')") public CommonResult<PageResult<InheritorWorkRespVO>> page(@Valid InheritorWorkPageReqVO req){return success(BeanUtils.toBean(service.getWorkPage(req),InheritorWorkRespVO.class));}
}
