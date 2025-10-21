package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/20 23:10
 */
@Mapper
public interface DishFlavorMapper {

    /**
     * 批量插入口味
     * @param flavors
     */
    void batchInsert(List<DishFlavor> flavors);

    void delete(List<Long> ids);

    /**
     * 根据菜品id查找所有对应的口味信息
     * @param dishId
     * @return
     */
    List<DishFlavor> getByDishId(Long dishId);
}
