package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.Setmeal;
import com.sky.enumeration.OperationType;
import com.sky.vo.SetmealVO;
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

    /**
     * 根据id查询套餐
     * @param id
     * @return
     */
    SetmealVO getById(Long id);

    /**
     * 新增套餐
     * @param setmeal
     */
    @AutoFill(OperationType.INSERT)
    void save(Setmeal setmeal);
}
