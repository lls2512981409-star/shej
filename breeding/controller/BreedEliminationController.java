package com.livestock.modules.breeding.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.breeding.entity.BreedElimination;
import com.livestock.modules.breeding.service.BreedEliminationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "淘汰管理")
@RestController
@RequestMapping("/breeding/elimination")
public class BreedEliminationController {

    @Resource
    private BreedEliminationService breedEliminationService;

    @ApiOperation("分页查询淘汰记录")
    @PreAuthorize("hasAuthority('breeding:elimination:list')")
    @GetMapping("/list")
    public Result<IPage<BreedElimination>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) String earTag) {
        IPage<BreedElimination> page = breedEliminationService.pageList(pageNum, pageSize, batchId, earTag);
        return Result.ok(page);
    }

    @ApiOperation("获取淘汰记录详情")
    @PreAuthorize("hasAuthority('breeding:elimination:query')")
    @GetMapping("/{id}")
    public Result<BreedElimination> getById(@PathVariable Long id) {
        return Result.ok(breedEliminationService.getById(id));
    }

    @ApiOperation("新增淘汰记录")
    @PreAuthorize("hasAuthority('breeding:elimination:add')")
    @OperationLog(module = "淘汰管理", operation = "新增淘汰记录")
    @PostMapping
    public Result<Void> add(@RequestBody BreedElimination breedElimination) {
        breedEliminationService.save(breedElimination);
        return Result.ok();
    }

    @ApiOperation("修改淘汰记录")
    @PreAuthorize("hasAuthority('breeding:elimination:edit')")
    @OperationLog(module = "淘汰管理", operation = "修改淘汰记录")
    @PutMapping
    public Result<Void> update(@RequestBody BreedElimination breedElimination) {
        breedEliminationService.updateById(breedElimination);
        return Result.ok();
    }

    @ApiOperation("删除淘汰记录")
    @PreAuthorize("hasAuthority('breeding:elimination:delete')")
    @OperationLog(module = "淘汰管理", operation = "删除淘汰记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        breedEliminationService.removeById(id);
        return Result.ok();
    }
}
