package com.livestock.modules.breeding.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.breeding.entity.BreedStock;
import com.livestock.modules.breeding.service.BreedStockService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDate;

@Api(tags = "存栏管理")
@RestController
@RequestMapping("/breeding/stock")
public class BreedStockController {

    @Resource
    private BreedStockService breedStockService;

    @ApiOperation("分页查询存栏记录")
    @PreAuthorize("hasAuthority('breeding:stock:list')")
    @GetMapping("/list")
    public Result<IPage<BreedStock>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) Long farmId,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate snapshotDate) {
        IPage<BreedStock> page = breedStockService.pageList(pageNum, pageSize, batchId, farmId, snapshotDate);
        return Result.ok(page);
    }

    @ApiOperation("获取存栏记录详情")
    @PreAuthorize("hasAuthority('breeding:stock:query')")
    @GetMapping("/{id}")
    public Result<BreedStock> getById(@PathVariable Long id) {
        return Result.ok(breedStockService.getById(id));
    }

    @ApiOperation("新增存栏记录")
    @PreAuthorize("hasAuthority('breeding:stock:add')")
    @OperationLog(module = "存栏管理", operation = "新增存栏记录")
    @PostMapping
    public Result<Void> add(@RequestBody BreedStock breedStock) {
        breedStockService.save(breedStock);
        return Result.ok();
    }

    @ApiOperation("修改存栏记录")
    @PreAuthorize("hasAuthority('breeding:stock:edit')")
    @OperationLog(module = "存栏管理", operation = "修改存栏记录")
    @PutMapping
    public Result<Void> update(@RequestBody BreedStock breedStock) {
        breedStockService.updateById(breedStock);
        return Result.ok();
    }

    @ApiOperation("删除存栏记录")
    @PreAuthorize("hasAuthority('breeding:stock:delete')")
    @OperationLog(module = "存栏管理", operation = "删除存栏记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        breedStockService.removeById(id);
        return Result.ok();
    }
}
