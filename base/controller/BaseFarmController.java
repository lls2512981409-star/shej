package com.livestock.modules.base.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.base.entity.BaseFarm;
import com.livestock.modules.base.service.BaseFarmService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Api(tags = "牧场管理")
@RestController
@RequestMapping("/base/farm")
public class BaseFarmController {

    @Resource
    private BaseFarmService baseFarmService;

    @ApiOperation("分页查询牧场列表")
    @PreAuthorize("hasAuthority('base:farm:list')")
    @GetMapping("/list")
    public Result<IPage<BaseFarm>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String farmName,
            @RequestParam(required = false) String breedCategory,
            @RequestParam(required = false) Integer status) {
        IPage<BaseFarm> page = baseFarmService.pageList(pageNum, pageSize, farmName, breedCategory, status);
        return Result.ok(page);
    }

    @ApiOperation("获取牧场详情")
    @PreAuthorize("hasAuthority('base:farm:query')")
    @GetMapping("/{id}")
    public Result<BaseFarm> getById(@PathVariable Long id) {
        return Result.ok(baseFarmService.getById(id));
    }

    @ApiOperation("获取所有牧场（下拉选择）")
    @PreAuthorize("hasAuthority('base:farm:list')")
    @GetMapping("/all")
    public Result<List<BaseFarm>> all() {
        return Result.ok(baseFarmService.list());
    }

    @ApiOperation("新增牧场")
    @PreAuthorize("hasAuthority('base:farm:add')")
    @OperationLog(module = "牧场管理", operation = "新增牧场")
    @PostMapping
    public Result<Void> add(@RequestBody BaseFarm baseFarm) {
        baseFarmService.save(baseFarm);
        return Result.ok();
    }

    @ApiOperation("修改牧场")
    @PreAuthorize("hasAuthority('base:farm:edit')")
    @OperationLog(module = "牧场管理", operation = "修改牧场")
    @PutMapping
    public Result<Void> update(@RequestBody BaseFarm baseFarm) {
        baseFarmService.updateById(baseFarm);
        return Result.ok();
    }

    @ApiOperation("删除牧场")
    @PreAuthorize("hasAuthority('base:farm:delete')")
    @OperationLog(module = "牧场管理", operation = "删除牧场")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        baseFarmService.removeById(id);
        return Result.ok();
    }
}
