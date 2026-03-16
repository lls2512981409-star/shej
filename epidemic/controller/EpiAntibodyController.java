package com.livestock.modules.epidemic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.epidemic.entity.EpiAntibody;
import com.livestock.modules.epidemic.service.EpiAntibodyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "抗体检测管理")
@RestController
@RequestMapping("/epidemic/antibody")
public class EpiAntibodyController {

    @Resource
    private EpiAntibodyService epiAntibodyService;

    @ApiOperation("分页查询抗体检测记录")
    @PreAuthorize("hasAuthority('epidemic:antibody:list')")
    @GetMapping("/list")
    public Result<IPage<EpiAntibody>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) String testItem) {
        IPage<EpiAntibody> page = epiAntibodyService.pageList(pageNum, pageSize, batchId, testItem);
        return Result.ok(page);
    }

    @ApiOperation("获取抗体检测详情")
    @PreAuthorize("hasAuthority('epidemic:antibody:query')")
    @GetMapping("/{id}")
    public Result<EpiAntibody> getById(@PathVariable Long id) {
        return Result.ok(epiAntibodyService.getById(id));
    }

    @ApiOperation("新增抗体检测记录")
    @PreAuthorize("hasAuthority('epidemic:antibody:add')")
    @OperationLog(module = "抗体检测管理", operation = "新增检测记录")
    @PostMapping
    public Result<Void> add(@RequestBody EpiAntibody epiAntibody) {
        epiAntibodyService.save(epiAntibody);
        return Result.ok();
    }

    @ApiOperation("修改抗体检测记录")
    @PreAuthorize("hasAuthority('epidemic:antibody:edit')")
    @OperationLog(module = "抗体检测管理", operation = "修改检测记录")
    @PutMapping
    public Result<Void> update(@RequestBody EpiAntibody epiAntibody) {
        epiAntibodyService.updateById(epiAntibody);
        return Result.ok();
    }

    @ApiOperation("删除抗体检测记录")
    @PreAuthorize("hasAuthority('epidemic:antibody:delete')")
    @OperationLog(module = "抗体检测管理", operation = "删除检测记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        epiAntibodyService.removeById(id);
        return Result.ok();
    }
}
