package com.livestock.modules.base.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.base.entity.BaseLivestock;
import com.livestock.modules.base.service.BaseLivestockService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "牲畜管理")
@RestController
@RequestMapping("/base/livestock")
public class BaseLivestockController {

    @Resource
    private BaseLivestockService baseLivestockService;

    @ApiOperation("分页查询牲畜列表")
    @PreAuthorize("hasAuthority('base:livestock:list')")
    @GetMapping("/list")
    public Result<IPage<BaseLivestock>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String earTag,
            @RequestParam(required = false) String species,
            @RequestParam(required = false) String breed,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) Long farmId,
            @RequestParam(required = false) String status) {
        IPage<BaseLivestock> page = baseLivestockService.pageList(pageNum, pageSize, earTag, species, breed, batchId, farmId, status);
        return Result.ok(page);
    }

    @ApiOperation("获取牲畜详情")
    @PreAuthorize("hasAuthority('base:livestock:query')")
    @GetMapping("/{id}")
    public Result<BaseLivestock> getById(@PathVariable Long id) {
        return Result.ok(baseLivestockService.getById(id));
    }

    @ApiOperation("新增牲畜")
    @PreAuthorize("hasAuthority('base:livestock:add')")
    @OperationLog(module = "牲畜管理", operation = "新增牲畜")
    @PostMapping
    public Result<Void> add(@RequestBody BaseLivestock baseLivestock) {
        baseLivestockService.save(baseLivestock);
        return Result.ok();
    }

    @ApiOperation("修改牲畜")
    @PreAuthorize("hasAuthority('base:livestock:edit')")
    @OperationLog(module = "牲畜管理", operation = "修改牲畜")
    @PutMapping
    public Result<Void> update(@RequestBody BaseLivestock baseLivestock) {
        baseLivestockService.updateById(baseLivestock);
        return Result.ok();
    }

    @ApiOperation("删除牲畜")
    @PreAuthorize("hasAuthority('base:livestock:delete')")
    @OperationLog(module = "牲畜管理", operation = "删除牲畜")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        baseLivestockService.removeById(id);
        return Result.ok();
    }
}
