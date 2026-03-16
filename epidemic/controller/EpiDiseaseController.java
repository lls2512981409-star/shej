package com.livestock.modules.epidemic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.epidemic.entity.EpiDisease;
import com.livestock.modules.epidemic.service.EpiDiseaseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "疾病诊疗管理")
@RestController
@RequestMapping("/epidemic/disease")
public class EpiDiseaseController {

    @Resource
    private EpiDiseaseService epiDiseaseService;

    @ApiOperation("分页查询疾病诊疗记录")
    @PreAuthorize("hasAuthority('epidemic:disease:list')")
    @GetMapping("/list")
    public Result<IPage<EpiDisease>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) String earTag,
            @RequestParam(required = false) String cureStatus) {
        IPage<EpiDisease> page = epiDiseaseService.pageList(pageNum, pageSize, batchId, earTag, cureStatus);
        return Result.ok(page);
    }

    @ApiOperation("获取疾病诊疗详情")
    @PreAuthorize("hasAuthority('epidemic:disease:query')")
    @GetMapping("/{id}")
    public Result<EpiDisease> getById(@PathVariable Long id) {
        return Result.ok(epiDiseaseService.getById(id));
    }

    @ApiOperation("新增疾病诊疗记录")
    @PreAuthorize("hasAuthority('epidemic:disease:add')")
    @OperationLog(module = "疾病诊疗管理", operation = "新增诊疗记录")
    @PostMapping
    public Result<Void> add(@RequestBody EpiDisease epiDisease) {
        epiDiseaseService.save(epiDisease);
        return Result.ok();
    }

    @ApiOperation("修改疾病诊疗记录")
    @PreAuthorize("hasAuthority('epidemic:disease:edit')")
    @OperationLog(module = "疾病诊疗管理", operation = "修改诊疗记录")
    @PutMapping
    public Result<Void> update(@RequestBody EpiDisease epiDisease) {
        epiDiseaseService.updateById(epiDisease);
        return Result.ok();
    }

    @ApiOperation("删除疾病诊疗记录")
    @PreAuthorize("hasAuthority('epidemic:disease:delete')")
    @OperationLog(module = "疾病诊疗管理", operation = "删除诊疗记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        epiDiseaseService.removeById(id);
        return Result.ok();
    }
}
