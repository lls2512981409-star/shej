package com.livestock.modules.epidemic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.epidemic.entity.EpiImmunePlan;
import com.livestock.modules.epidemic.service.EpiImmunePlanService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "免疫计划管理")
@RestController
@RequestMapping("/epidemic/immunePlan")
public class EpiImmunePlanController {

    @Resource
    private EpiImmunePlanService epiImmunePlanService;

    @ApiOperation("分页查询免疫计划")
    @PreAuthorize("hasAuthority('epidemic:immunePlan:list')")
    @GetMapping("/list")
    public Result<IPage<EpiImmunePlan>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String species,
            @RequestParam(required = false) String stage) {
        IPage<EpiImmunePlan> page = epiImmunePlanService.pageList(pageNum, pageSize, species, stage);
        return Result.ok(page);
    }

    @ApiOperation("获取免疫计划详情")
    @PreAuthorize("hasAuthority('epidemic:immunePlan:query')")
    @GetMapping("/{id}")
    public Result<EpiImmunePlan> getById(@PathVariable Long id) {
        return Result.ok(epiImmunePlanService.getById(id));
    }

    @ApiOperation("新增免疫计划")
    @PreAuthorize("hasAuthority('epidemic:immunePlan:add')")
    @OperationLog(module = "免疫计划管理", operation = "新增免疫计划")
    @PostMapping
    public Result<Void> add(@RequestBody EpiImmunePlan epiImmunePlan) {
        epiImmunePlanService.save(epiImmunePlan);
        return Result.ok();
    }

    @ApiOperation("修改免疫计划")
    @PreAuthorize("hasAuthority('epidemic:immunePlan:edit')")
    @OperationLog(module = "免疫计划管理", operation = "修改免疫计划")
    @PutMapping
    public Result<Void> update(@RequestBody EpiImmunePlan epiImmunePlan) {
        epiImmunePlanService.updateById(epiImmunePlan);
        return Result.ok();
    }

    @ApiOperation("删除免疫计划")
    @PreAuthorize("hasAuthority('epidemic:immunePlan:delete')")
    @OperationLog(module = "免疫计划管理", operation = "删除免疫计划")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        epiImmunePlanService.removeById(id);
        return Result.ok();
    }
}
