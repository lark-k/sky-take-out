package com.sky.service;

import com.sky.dto.DishDTO;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/20 22:54
 */
public interface DishService {

    /**
     * 新增菜品
     * @param dishDTO
     */
    void saveDishAndFlavor(DishDTO dishDTO);
}
