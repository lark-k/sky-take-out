package com.sky.mapper;

import com.sky.entity.Setmeal;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/21 18:20
 */
@Mapper
public interface SetmealDishMapper {
    /**
     * 根据dish_id查找setmeal_id
     * @param ids
     * @return
     */
    List<Long> getByDishId(List<Long> ids);
}
