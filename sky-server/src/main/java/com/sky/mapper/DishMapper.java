package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/19 19:19
 */
@Mapper
public interface DishMapper {
    /**
     * 判断该分类下是否还有菜品
     * @param categoryId
     * @return
     */
    Integer isExistDish(Long categoryId);

    /**
     * 新增菜品
     * @param dish
     */
    @AutoFill(OperationType.INSERT)
    void insert(Dish dish);
}
