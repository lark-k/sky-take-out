package com.sky.mapper;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/19 12:01
 */
@Mapper
public interface CategoryMapper {
    /**
     * 条件分页查询套餐分类信息
     * @param categoryPageQueryDTO
     * @return
     */
    public List<Category> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * 新增菜品/套餐分类
     * @param category
     */
    void save(Category category);

    /**
     * 根据分类类型查询
     * @param type
     * @return
     */
    List<Category> queryByCategory(Integer type,String name);

    /**
     * 修改分类信息
     * @param category
     */
    void update(Category category);

    void delete(Long id);
}
