package com.livestock.modules.breeding.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.breeding.entity.BreedFeed;
import com.livestock.modules.breeding.service.BreedFeedService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDate;

@Api(tags = "饲喂管理")
@RestController
@RequestMapping("/breeding/feed")
public class BreedFeedController {

    @Resource
    private BreedFeedService breedFeedService;

    @ApiOperation("分页查询饲喂记录")
    @PreAuthorize("hasAuthority('breeding:feed:list')")
    @GetMapping("/list")
    public Result<IPage<BreedFeed>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long batchId,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate feedDateStart,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate feedDateEnd) {
        IPage<BreedFeed> page = breedFeedService.pageList(pageNum, pageSize, batchId, feedDateStart, feedDateEnd);
        return Result.ok(page);
    }

    @ApiOperation("获取饲喂记录详情")
    @PreAuthorize("hasAuthority('breeding:feed:query')")
    @GetMapping("/{id}")
    public Result<BreedFeed> getById(@PathVariable Long id) {
        return Result.ok(breedFeedService.getById(id));
    }

    @ApiOperation("新增饲喂记录")
    @PreAuthorize("hasAuthority('breeding:feed:add')")
    @OperationLog(module = "饲喂管理", operation = "新增饲喂记录")
    @PostMapping
    public Result<Void> add(@RequestBody BreedFeed breedFeed) {
        breedFeedService.save(breedFeed);
        return Result.ok();
    }

    @ApiOperation("修改饲喂记录")
    @PreAuthorize("hasAuthority('breeding:feed:edit')")
    @OperationLog(module = "饲喂管理", operation = "修改饲喂记录")
    @PutMapping
    public Result<Void> update(@RequestBody BreedFeed breedFeed) {
        breedFeedService.updateById(breedFeed);
        return Result.ok();
    }

    @ApiOperation("删除饲喂记录")
    @PreAuthorize("hasAuthority('breeding:feed:delete')")
    @OperationLog(module = "饲喂管理", operation = "删除饲喂记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        breedFeedService.removeById(id);
        return Result.ok();
    }
}
