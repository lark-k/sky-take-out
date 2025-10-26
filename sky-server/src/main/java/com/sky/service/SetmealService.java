package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;

import java.util.List;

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

    /**
     * 分页查询套餐信息
     * @param setmealPageQueryDTO
     * @return
     */
    List<SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * 修改套餐信息
     */
    void updateSetMeal(SetmealDTO setmealDTO);

    /**
     * 修改套餐售卖状态
     * @param id
     * @param status
     */
    void updateStatus(Long id, Integer status);

    /**
     * 批量/单个删除套餐
     * @param ids
     */
    void deleteSetmeal(List<Long> ids);

    /**
     * 根据分类id查询套餐
     * @param categoryId
     * @return
     */
    List<Setmeal> getByCategoryId(Long categoryId);

    /**
     * 根据套餐id查询包含的菜品
     * @return
     */
    List<DishItemVO> getDishBySetmealId(Long id);
}
