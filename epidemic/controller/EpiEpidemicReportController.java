package com.livestock.modules.epidemic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.epidemic.entity.EpiEpidemicReport;
import com.livestock.modules.epidemic.service.EpiEpidemicReportService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "疫情上报管理")
@RestController
@RequestMapping("/epidemic/report")
public class EpiEpidemicReportController {

    @Resource
    private EpiEpidemicReportService epiEpidemicReportService;

    @ApiOperation("分页查询疫情上报记录")
    @PreAuthorize("hasAuthority('epidemic:report:list')")
    @GetMapping("/list")
    public Result<IPage<EpiEpidemicReport>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long farmId,
            @RequestParam(required = false) String status) {
        IPage<EpiEpidemicReport> page = epiEpidemicReportService.pageList(pageNum, pageSize, farmId, status);
        return Result.ok(page);
    }

    @ApiOperation("获取疫情上报详情")
    @PreAuthorize("hasAuthority('epidemic:report:query')")
    @GetMapping("/{id}")
    public Result<EpiEpidemicReport> getById(@PathVariable Long id) {
        return Result.ok(epiEpidemicReportService.getById(id));
    }

    @ApiOperation("新增疫情上报")
    @PreAuthorize("hasAuthority('epidemic:report:add')")
    @OperationLog(module = "疫情上报管理", operation = "新增疫情上报")
    @PostMapping
    public Result<Void> add(@RequestBody EpiEpidemicReport epiEpidemicReport) {
        epiEpidemicReportService.save(epiEpidemicReport);
        return Result.ok();
    }

    @ApiOperation("修改疫情上报")
    @PreAuthorize("hasAuthority('epidemic:report:edit')")
    @OperationLog(module = "疫情上报管理", operation = "修改疫情上报")
    @PutMapping
    public Result<Void> update(@RequestBody EpiEpidemicReport epiEpidemicReport) {
        epiEpidemicReportService.updateById(epiEpidemicReport);
        return Result.ok();
    }

    @ApiOperation("更新疫情上报状态")
    @PreAuthorize("hasAuthority('epidemic:report:edit')")
    @OperationLog(module = "疫情上报管理", operation = "更新状态")
    @PutMapping("/status")
    public Result<Void> updateStatus(@RequestParam Long id, @RequestParam String status) {
        EpiEpidemicReport report = new EpiEpidemicReport();
        report.setId(id);
        report.setStatus(status);
        epiEpidemicReportService.updateById(report);
        return Result.ok();
    }

    @ApiOperation("删除疫情上报")
    @PreAuthorize("hasAuthority('epidemic:report:delete')")
    @OperationLog(module = "疫情上报管理", operation = "删除疫情上报")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        epiEpidemicReportService.removeById(id);
        return Result.ok();
    }
}
