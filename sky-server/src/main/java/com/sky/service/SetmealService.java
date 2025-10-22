package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.vo.SetmealVO;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/22 11:44
 */
public interface SetmealService {
    /**
     * 根据id查询套餐
     * @param id
     * @return
     */
    SetmealVO getById(Long id);

    /**
     * 新增套餐
     *
     * @param setmealDTO
     */
    void saveSetMeal(SetmealDTO setmealDTO);
}
