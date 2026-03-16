package com.livestock.modules.base.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.base.entity.BaseDictData;
import com.livestock.modules.base.entity.BaseDictType;
import com.livestock.modules.base.service.BaseDictDataService;
import com.livestock.modules.base.service.BaseDictTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Api(tags = "字典管理")
@RestController
@RequestMapping("/base/dict")
public class BaseDictController {

    @Resource
    private BaseDictTypeService baseDictTypeService;

    @Resource
    private BaseDictDataService baseDictDataService;

    // ==================== 字典类型 ====================

    @ApiOperation("分页查询字典类型")
    @PreAuthorize("hasAuthority('base:dict:list')")
    @GetMapping("/type/list")
    public Result<IPage<BaseDictType>> typeList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String dictName) {
        IPage<BaseDictType> page = baseDictTypeService.pageList(pageNum, pageSize, dictName);
        return Result.ok(page);
    }

    @ApiOperation("获取字典类型详情")
    @PreAuthorize("hasAuthority('base:dict:query')")
    @GetMapping("/type/{id}")
    public Result<BaseDictType> getTypeById(@PathVariable Long id) {
        return Result.ok(baseDictTypeService.getById(id));
    }

    @ApiOperation("新增字典类型")
    @PreAuthorize("hasAuthority('base:dict:add')")
    @OperationLog(module = "字典管理", operation = "新增字典类型")
    @PostMapping("/type")
    public Result<Void> addType(@RequestBody BaseDictType baseDictType) {
        baseDictTypeService.save(baseDictType);
        return Result.ok();
    }

    @ApiOperation("修改字典类型")
    @PreAuthorize("hasAuthority('base:dict:edit')")
    @OperationLog(module = "字典管理", operation = "修改字典类型")
    @PutMapping("/type")
    public Result<Void> updateType(@RequestBody BaseDictType baseDictType) {
        baseDictTypeService.updateById(baseDictType);
        return Result.ok();
    }

    @ApiOperation("删除字典类型")
    @PreAuthorize("hasAuthority('base:dict:delete')")
    @OperationLog(module = "字典管理", operation = "删除字典类型")
    @DeleteMapping("/type/{id}")
    public Result<Void> deleteType(@PathVariable Long id) {
        baseDictTypeService.removeById(id);
        return Result.ok();
    }

    // ==================== 字典数据 ====================

    @ApiOperation("分页查询字典数据")
    @PreAuthorize("hasAuthority('base:dict:list')")
    @GetMapping("/data/list")
    public Result<IPage<BaseDictData>> dataList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long dictTypeId) {
        IPage<BaseDictData> page = baseDictDataService.pageList(pageNum, pageSize, dictTypeId);
        return Result.ok(page);
    }

    @ApiOperation("根据字典编码获取字典数据（下拉选择）")
    @PreAuthorize("hasAuthority('base:dict:list')")
    @GetMapping("/data/type/{dictCode}")
    public Result<List<BaseDictData>> dataByTypeCode(@PathVariable String dictCode) {
        return Result.ok(baseDictDataService.listByDictCode(dictCode));
    }

    @ApiOperation("新增字典数据")
    @PreAuthorize("hasAuthority('base:dict:add')")
    @OperationLog(module = "字典管理", operation = "新增字典数据")
    @PostMapping("/data")
    public Result<Void> addData(@RequestBody BaseDictData baseDictData) {
        baseDictDataService.save(baseDictData);
        return Result.ok();
    }

    @ApiOperation("修改字典数据")
    @PreAuthorize("hasAuthority('base:dict:edit')")
    @OperationLog(module = "字典管理", operation = "修改字典数据")
    @PutMapping("/data")
    public Result<Void> updateData(@RequestBody BaseDictData baseDictData) {
        baseDictDataService.updateById(baseDictData);
        return Result.ok();
    }

    @ApiOperation("删除字典数据")
    @PreAuthorize("hasAuthority('base:dict:delete')")
    @OperationLog(module = "字典管理", operation = "删除字典数据")
    @DeleteMapping("/data/{id}")
    public Result<Void> deleteData(@PathVariable Long id) {
        baseDictDataService.removeById(id);
        return Result.ok();
    }
}
