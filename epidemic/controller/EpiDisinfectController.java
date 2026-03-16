package com.livestock.modules.epidemic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.epidemic.entity.EpiDisinfect;
import com.livestock.modules.epidemic.service.EpiDisinfectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDate;

@Api(tags = "消毒驱虫管理")
@RestController
@RequestMapping("/epidemic/disinfect")
public class EpiDisinfectController {

    @Resource
    private EpiDisinfectService epiDisinfectService;

    @ApiOperation("分页查询消毒驱虫记录")
    @PreAuthorize("hasAuthority('epidemic:disinfect:list')")
    @GetMapping("/list")
    public Result<IPage<EpiDisinfect>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long farmId,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate recordDateStart,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate recordDateEnd) {
        IPage<EpiDisinfect> page = epiDisinfectService.pageList(pageNum, pageSize, farmId, type, recordDateStart, recordDateEnd);
        return Result.ok(page);
    }

    @ApiOperation("获取消毒驱虫记录详情")
    @PreAuthorize("hasAuthority('epidemic:disinfect:query')")
    @GetMapping("/{id}")
    public Result<EpiDisinfect> getById(@PathVariable Long id) {
        return Result.ok(epiDisinfectService.getById(id));
    }

    @ApiOperation("新增消毒驱虫记录")
    @PreAuthorize("hasAuthority('epidemic:disinfect:add')")
    @OperationLog(module = "消毒驱虫管理", operation = "新增记录")
    @PostMapping
    public Result<Void> add(@RequestBody EpiDisinfect epiDisinfect) {
        epiDisinfectService.save(epiDisinfect);
        return Result.ok();
    }

    @ApiOperation("修改消毒驱虫记录")
    @PreAuthorize("hasAuthority('epidemic:disinfect:edit')")
    @OperationLog(module = "消毒驱虫管理", operation = "修改记录")
    @PutMapping
    public Result<Void> update(@RequestBody EpiDisinfect epiDisinfect) {
        epiDisinfectService.updateById(epiDisinfect);
        return Result.ok();
    }

    @ApiOperation("删除消毒驱虫记录")
    @PreAuthorize("hasAuthority('epidemic:disinfect:delete')")
    @OperationLog(module = "消毒驱虫管理", operation = "删除记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        epiDisinfectService.removeById(id);
        return Result.ok();
    }
}
