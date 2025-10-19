package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/19 19:28
 */
@Mapper
public interface SetmealMapper {
    /**
     * 判断该分类下是否还有套餐
     * @param categoryId
     * @return
     */
    Integer isExistSetmeal(Long categoryId);
}
