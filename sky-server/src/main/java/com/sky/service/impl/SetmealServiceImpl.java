package com.sky.service.impl;

import com.sky.mapper.CategoryMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.service.SetmealService;
import com.sky.vo.SetmealVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.stream.Stream;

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
}
