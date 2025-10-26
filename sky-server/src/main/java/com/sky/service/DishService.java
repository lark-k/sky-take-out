package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.vo.DishVO;

import java.util.List;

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

    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */
    List<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 批量删除菜品
     * @param ids
     */
    void batchDelete(List<Long> ids);

    /**
     * 根据菜品id查找菜品数据
     * @param id
     * @return
     */
    DishVO getById(Long id);

    /**
     * 更新菜品和口味信息
     * @param dishDTO
     */
    void updateDishWithFlavor(DishDTO dishDTO);

    /**
     * 修改菜品是否起售
     * @param dish
     */
    void setDishStatus(Dish dish);

    /**
     * 根据分类id查找菜品
     * @param categoryId
     * @return
     */
    List<Dish> getByCategoryId(Long categoryId);

    /**
     * 根据分类id查找菜品和对应口味
     * @param categoryId
     * @return
     */
    List<DishVO> getDishWithFlavorByCategoryId(Long categoryId);
}
