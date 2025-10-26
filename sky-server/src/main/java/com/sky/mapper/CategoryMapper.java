package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.enumeration.OperationType;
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
    @AutoFill(value = OperationType.INSERT)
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
    @AutoFill(OperationType.UPDATE)
    void update(Category category);

    void delete(Long id);


    /**
     * 增加菜品时，根据类型查询所有菜品/套餐
     * @param type
     * @return
     */
    List<Category> saveDishByCategory(Integer type);

    /**
     * 根据分类id查找分类name
     * @param categoryId
     * @return
     */
    String getCategoryNameById(Long categoryId);

    /**
     * 用户端显示分类信息
     * @param type
     * @return
     */
    List<Category> queryDishOrSetmealByCategory(Integer type);
}
