package com.livestock.modules.epidemic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.epidemic.entity.EpiImmune;
import com.livestock.modules.epidemic.service.EpiImmuneService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Api(tags = "免疫记录管理")
@RestController
@RequestMapping("/epidemic/immune")
public class EpiImmuneController {

    @Resource
    private EpiImmuneService epiImmuneService;

    @ApiOperation("分页查询免疫记录")
    @PreAuthorize("hasAuthority('epidemic:immune:list')")
    @GetMapping("/list")
    public Result<IPage<EpiImmune>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) String earTag,
            @RequestParam(required = false) String vaccineType) {
        IPage<EpiImmune> page = epiImmuneService.pageList(pageNum, pageSize, batchId, earTag, vaccineType);
        return Result.ok(page);
    }

    @ApiOperation("获取即将到期的免疫记录")
    @PreAuthorize("hasAuthority('epidemic:immune:list')")
    @GetMapping("/upcoming")
    public Result<List<EpiImmune>> upcoming(@RequestParam(defaultValue = "7") Integer days) {
        return Result.ok(epiImmuneService.getUpcomingImmunizations(days));
    }

    @ApiOperation("获取免疫记录详情")
    @PreAuthorize("hasAuthority('epidemic:immune:query')")
    @GetMapping("/{id}")
    public Result<EpiImmune> getById(@PathVariable Long id) {
        return Result.ok(epiImmuneService.getById(id));
    }

    @ApiOperation("新增免疫记录")
    @PreAuthorize("hasAuthority('epidemic:immune:add')")
    @OperationLog(module = "免疫记录管理", operation = "新增免疫记录")
    @PostMapping
    public Result<Void> add(@RequestBody EpiImmune epiImmune) {
        epiImmuneService.save(epiImmune);
        return Result.ok();
    }

    @ApiOperation("修改免疫记录")
    @PreAuthorize("hasAuthority('epidemic:immune:edit')")
    @OperationLog(module = "免疫记录管理", operation = "修改免疫记录")
    @PutMapping
    public Result<Void> update(@RequestBody EpiImmune epiImmune) {
        epiImmuneService.updateById(epiImmune);
        return Result.ok();
    }

    @ApiOperation("删除免疫记录")
    @PreAuthorize("hasAuthority('epidemic:immune:delete')")
    @OperationLog(module = "免疫记录管理", operation = "删除免疫记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        epiImmuneService.removeById(id);
        return Result.ok();
    }
}
