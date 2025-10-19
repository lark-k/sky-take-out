package com.sky.service.impl;

import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.mapper.CategoryMapper;
import com.sky.service.CategoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/19 11:57
 */
@Service
public class CategoryServiceImpl implements CategoryService {
    @Resource
    private CategoryMapper categoryMapper;
    /**
     * 条件分页查询
     * @param categoryPageQueryDTO
     * @return
     */
    @Override
    public List<Category> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO) {
        List<Category> categories = categoryMapper.pageQuery(categoryPageQueryDTO);
        return categories;
    }
}
