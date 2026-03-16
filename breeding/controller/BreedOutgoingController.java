package com.livestock.modules.breeding.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.breeding.entity.BreedOutgoing;
import com.livestock.modules.breeding.service.BreedOutgoingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDate;

@Api(tags = "出栏管理")
@RestController
@RequestMapping("/breeding/outgoing")
public class BreedOutgoingController {

    @Resource
    private BreedOutgoingService breedOutgoingService;

    @ApiOperation("分页查询出栏记录")
    @PreAuthorize("hasAuthority('breeding:outgoing:list')")
    @GetMapping("/list")
    public Result<IPage<BreedOutgoing>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) String earTag,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate outDateStart,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate outDateEnd) {
        IPage<BreedOutgoing> page = breedOutgoingService.pageList(pageNum, pageSize, batchId, earTag, outDateStart, outDateEnd);
        return Result.ok(page);
    }

    @ApiOperation("获取出栏记录详情")
    @PreAuthorize("hasAuthority('breeding:outgoing:query')")
    @GetMapping("/{id}")
    public Result<BreedOutgoing> getById(@PathVariable Long id) {
        return Result.ok(breedOutgoingService.getById(id));
    }

    @ApiOperation("新增出栏记录")
    @PreAuthorize("hasAuthority('breeding:outgoing:add')")
    @OperationLog(module = "出栏管理", operation = "新增出栏记录")
    @PostMapping
    public Result<Void> add(@RequestBody BreedOutgoing breedOutgoing) {
        breedOutgoingService.save(breedOutgoing);
        return Result.ok();
    }

    @ApiOperation("修改出栏记录")
    @PreAuthorize("hasAuthority('breeding:outgoing:edit')")
    @OperationLog(module = "出栏管理", operation = "修改出栏记录")
    @PutMapping
    public Result<Void> update(@RequestBody BreedOutgoing breedOutgoing) {
        breedOutgoingService.updateById(breedOutgoing);
        return Result.ok();
    }

    @ApiOperation("删除出栏记录")
    @PreAuthorize("hasAuthority('breeding:outgoing:delete')")
    @OperationLog(module = "出栏管理", operation = "删除出栏记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        breedOutgoingService.removeById(id);
        return Result.ok();
    }
}
