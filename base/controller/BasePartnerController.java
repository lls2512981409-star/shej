package com.livestock.modules.base.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.livestock.common.annotation.OperationLog;
import com.livestock.common.result.Result;
import com.livestock.modules.base.entity.BasePartner;
import com.livestock.modules.base.service.BasePartnerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Api(tags = "合作伙伴管理")
@RestController
@RequestMapping("/base/partner")
public class BasePartnerController {

    @Resource
    private BasePartnerService basePartnerService;

    @ApiOperation("分页查询合作伙伴列表")
    @PreAuthorize("hasAuthority('base:partner:list')")
    @GetMapping("/list")
    public Result<IPage<BasePartner>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String partnerName,
            @RequestParam(required = false) String partnerType,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer status) {
        IPage<BasePartner> page = basePartnerService.pageList(pageNum, pageSize, partnerName, partnerType, category, status);
        return Result.ok(page);
    }

    @ApiOperation("获取合作伙伴详情")
    @PreAuthorize("hasAuthority('base:partner:query')")
    @GetMapping("/{id}")
    public Result<BasePartner> getById(@PathVariable Long id) {
        return Result.ok(basePartnerService.getById(id));
    }

    @ApiOperation("获取所有合作伙伴（下拉选择）")
    @PreAuthorize("hasAuthority('base:partner:list')")
    @GetMapping("/all")
    public Result<List<BasePartner>> all(@RequestParam(required = false) String partnerType) {
        LambdaQueryWrapper<BasePartner> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.hasText(partnerType), BasePartner::getPartnerType, partnerType)
                .eq(BasePartner::getStatus, 1);
        return Result.ok(basePartnerService.list(wrapper));
    }

    @ApiOperation("新增合作伙伴")
    @PreAuthorize("hasAuthority('base:partner:add')")
    @OperationLog(module = "合作伙伴管理", operation = "新增合作伙伴")
    @PostMapping
    public Result<Void> add(@RequestBody BasePartner basePartner) {
        basePartnerService.save(basePartner);
        return Result.ok();
    }

    @ApiOperation("修改合作伙伴")
    @PreAuthorize("hasAuthority('base:partner:edit')")
    @OperationLog(module = "合作伙伴管理", operation = "修改合作伙伴")
    @PutMapping
    public Result<Void> update(@RequestBody BasePartner basePartner) {
        basePartnerService.updateById(basePartner);
        return Result.ok();
    }

    @ApiOperation("删除合作伙伴")
    @PreAuthorize("hasAuthority('base:partner:delete')")
    @OperationLog(module = "合作伙伴管理", operation = "删除合作伙伴")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        basePartnerService.removeById(id);
        return Result.ok();
    }
}
