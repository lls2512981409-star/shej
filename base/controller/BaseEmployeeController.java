package com.livestock.modules.base.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.base.entity.BaseEmployee;
import com.livestock.modules.base.service.BaseEmployeeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "员工管理")
@RestController
@RequestMapping("/base/employee")
public class BaseEmployeeController {

    @Resource
    private BaseEmployeeService baseEmployeeService;

    @ApiOperation("分页查询员工列表")
    @PreAuthorize("hasAuthority('base:employee:list')")
    @GetMapping("/list")
    public Result<IPage<BaseEmployee>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String empName,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Integer status) {
        IPage<BaseEmployee> page = baseEmployeeService.pageList(pageNum, pageSize, empName, position, phone, status);
        return Result.ok(page);
    }

    @ApiOperation("获取员工详情")
    @PreAuthorize("hasAuthority('base:employee:query')")
    @GetMapping("/{id}")
    public Result<BaseEmployee> getById(@PathVariable Long id) {
        return Result.ok(baseEmployeeService.getById(id));
    }

    @ApiOperation("新增员工")
    @PreAuthorize("hasAuthority('base:employee:add')")
    @OperationLog(module = "员工管理", operation = "新增员工")
    @PostMapping
    public Result<Void> add(@RequestBody BaseEmployee baseEmployee) {
        baseEmployeeService.save(baseEmployee);
        return Result.ok();
    }

    @ApiOperation("修改员工")
    @PreAuthorize("hasAuthority('base:employee:edit')")
    @OperationLog(module = "员工管理", operation = "修改员工")
    @PutMapping
    public Result<Void> update(@RequestBody BaseEmployee baseEmployee) {
        baseEmployeeService.updateById(baseEmployee);
        return Result.ok();
    }

    @ApiOperation("删除员工")
    @PreAuthorize("hasAuthority('base:employee:delete')")
    @OperationLog(module = "员工管理", operation = "删除员工")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        baseEmployeeService.removeById(id);
        return Result.ok();
    }
}
