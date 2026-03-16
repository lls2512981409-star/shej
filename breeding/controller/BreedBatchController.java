package com.livestock.modules.breeding.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.breeding.entity.BreedBatch;
import com.livestock.modules.breeding.service.BreedBatchService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Api(tags = "养殖批次管理")
@RestController
@RequestMapping("/breeding/batch")
public class BreedBatchController {

    @Resource
    private BreedBatchService breedBatchService;

    @ApiOperation("分页查询养殖批次")
    @PreAuthorize("hasAuthority('breeding:batch:list')")
    @GetMapping("/list")
    public Result<IPage<BreedBatch>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String batchNo,
            @RequestParam(required = false) Long farmId,
            @RequestParam(required = false) String species,
            @RequestParam(required = false) String status) {
        IPage<BreedBatch> page = breedBatchService.pageList(pageNum, pageSize, batchNo, farmId, species, status);
        return Result.ok(page);
    }

    @ApiOperation("获取养殖批次详情")
    @PreAuthorize("hasAuthority('breeding:batch:query')")
    @GetMapping("/{id}")
    public Result<BreedBatch> getById(@PathVariable Long id) {
        return Result.ok(breedBatchService.getById(id));
    }

    @ApiOperation("获取所有批次（下拉选择）")
    @PreAuthorize("hasAuthority('breeding:batch:list')")
    @GetMapping("/all")
    public Result<List<BreedBatch>> all() {
        return Result.ok(breedBatchService.list());
    }

    @ApiOperation("新增养殖批次")
    @PreAuthorize("hasAuthority('breeding:batch:add')")
    @OperationLog(module = "养殖批次管理", operation = "新增批次")
    @PostMapping
    public Result<Void> add(@RequestBody BreedBatch breedBatch) {
        breedBatchService.save(breedBatch);
        return Result.ok();
    }

    @ApiOperation("修改养殖批次")
    @PreAuthorize("hasAuthority('breeding:batch:edit')")
    @OperationLog(module = "养殖批次管理", operation = "修改批次")
    @PutMapping
    public Result<Void> update(@RequestBody BreedBatch breedBatch) {
        breedBatchService.updateById(breedBatch);
        return Result.ok();
    }

    @ApiOperation("删除养殖批次")
    @PreAuthorize("hasAuthority('breeding:batch:delete')")
    @OperationLog(module = "养殖批次管理", operation = "删除批次")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        breedBatchService.removeById(id);
        return Result.ok();
    }
}
