package com.livestock.modules.breeding.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.breeding.entity.BreedGrowth;
import com.livestock.modules.breeding.service.BreedGrowthService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "生长记录管理")
@RestController
@RequestMapping("/breeding/growth")
public class BreedGrowthController {

    @Resource
    private BreedGrowthService breedGrowthService;

    @ApiOperation("分页查询生长记录")
    @PreAuthorize("hasAuthority('breeding:growth:list')")
    @GetMapping("/list")
    public Result<IPage<BreedGrowth>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) Long livestockId) {
        IPage<BreedGrowth> page = breedGrowthService.pageList(pageNum, pageSize, batchId, livestockId);
        return Result.ok(page);
    }

    @ApiOperation("获取生长记录详情")
    @PreAuthorize("hasAuthority('breeding:growth:query')")
    @GetMapping("/{id}")
    public Result<BreedGrowth> getById(@PathVariable Long id) {
        return Result.ok(breedGrowthService.getById(id));
    }

    @ApiOperation("新增生长记录")
    @PreAuthorize("hasAuthority('breeding:growth:add')")
    @OperationLog(module = "生长记录管理", operation = "新增生长记录")
    @PostMapping
    public Result<Void> add(@RequestBody BreedGrowth breedGrowth) {
        breedGrowthService.save(breedGrowth);
        return Result.ok();
    }

    @ApiOperation("修改生长记录")
    @PreAuthorize("hasAuthority('breeding:growth:edit')")
    @OperationLog(module = "生长记录管理", operation = "修改生长记录")
    @PutMapping
    public Result<Void> update(@RequestBody BreedGrowth breedGrowth) {
        breedGrowthService.updateById(breedGrowth);
        return Result.ok();
    }

    @ApiOperation("删除生长记录")
    @PreAuthorize("hasAuthority('breeding:growth:delete')")
    @OperationLog(module = "生长记录管理", operation = "删除生长记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        breedGrowthService.removeById(id);
        return Result.ok();
    }
}
