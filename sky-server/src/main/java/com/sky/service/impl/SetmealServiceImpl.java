package com.sky.service.impl;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.mapper.CategoryMapper;
import com.sky.mapper.SetmealDishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.service.SetmealService;
import com.sky.vo.SetmealVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/22 11:44
 */
@Service
public class SetmealServiceImpl implements SetmealService {
    @Resource
    private SetmealMapper setmealMapper;
    @Resource
    private CategoryMapper categoryMapper;
    @Resource
    private SetmealDishMapper setmealDishMapper;

    /**
     * 根据id查询套餐
     * @param id
     * @return
     */
    @Override
    public SetmealVO getById(Long id) {
        SetmealVO setmealVO = setmealMapper.getById(id);
        String categoryName = categoryMapper.getCategoryNameById(setmealVO.getCategoryId());
        setmealVO.setCategoryName(categoryName);
        return setmealVO;
    }

    /**
     * 新增套餐
     * @param setmealDTO
     */
    @Override
    public void saveSetMeal(SetmealDTO setmealDTO) {
        Setmeal setmeal = new Setmeal();
        // 将dto转换为JavaBean
        BeanUtils.copyProperties(setmealDTO,setmeal);
        // 1. 保存套餐信息(id自增后返回，用于关联菜品表)
        setmealMapper.save(setmeal);
        Long setMealId = setmeal.getId();
        // 2. 保存套餐下的菜品信息
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        for (SetmealDish setmealDish : setmealDishes) {
            // 给菜品表关联套餐表id
            setmealDish.setSetmealId(setMealId);
        }
        setmealDishMapper.batchAdd(setmealDishes);
    }

    /**
     * 分页查询套餐信息
     * @param setmealPageQueryDTO
     * @return
     */
    @Override
    public List<SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO) {
        List<SetmealVO> setmeals = setmealMapper.pageQuery(setmealPageQueryDTO);
        return setmeals;
    }
}
