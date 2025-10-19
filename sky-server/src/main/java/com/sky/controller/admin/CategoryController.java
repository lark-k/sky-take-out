package com.sky.controller.admin;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/19 11:44
 */
@Api(tags = "分类相关接口")
@RequestMapping(value = "/admin/category")
@RestController
@Slf4j
public class CategoryController {

    @Resource
    private CategoryService categoryService;

    /**
     * 分页查询分类套餐信息
     * @param categoryPageQueryDTO
     * @return
     */
    @ApiOperation(value = "分页查询分类")
    @GetMapping(value = "/page")
    public Result pageQuery(CategoryPageQueryDTO categoryPageQueryDTO){
        // 开始分页
        PageHelper.startPage(categoryPageQueryDTO.getPage(),categoryPageQueryDTO.getPageSize());
        // 分页条件查询
        List<Category> categories = categoryService.pageQuery(categoryPageQueryDTO);
        PageInfo<Category> categoryPageInfo = new PageInfo<>(categories);
        PageResult pageResult = new PageResult(categoryPageInfo.getTotal(), categoryPageInfo.getList());
        return Result.success(pageResult);
    }

    /**
     * 新增菜品/套餐分类
     * @param categoryDTO
     * @return
     */
    @ApiOperation(value = "新增分类")
    @PostMapping
    public Result saveCategory(@RequestBody CategoryDTO categoryDTO){
        categoryService.saveCategory(categoryDTO);
        return Result.success();
    }
}
