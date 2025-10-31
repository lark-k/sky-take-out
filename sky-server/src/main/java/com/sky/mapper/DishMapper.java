package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/19 19:19
 */
@Mapper
public interface DishMapper {
    /**
     * 判断该分类下是否还有菜品
     * @param categoryId
     * @return
     */
    Integer isExistDish(Long categoryId);

    /**
     * 新增菜品
     * @param dish
     */
    @AutoFill(OperationType.INSERT)
    void insert(Dish dish);

    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */
    List<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 根据id查找菜品
     * @param ids
     * @return
     */
    List<Dish> getById(List<Long> ids);

    void delete(List<Long> ids);

    /**
     * 根据菜品id查找菜品数据，用于更新菜品时的信息回显（涉及级联查询）
     * @param id
     * @return
     */
    DishVO queryDishVO(Long id);

    /**
     * 更新菜品信息
     * @param dish
     */
    @AutoFill(OperationType.UPDATE)
    void update(Dish dish);

    /**
     * 根据分类id查找菜品
     * @param categoryId
     * @return
     */
    @Select(value = "select * from dish where category_id = #{categoryId}")
    List<Dish> getByCategoryId(Long categoryId);

    /**
     * 根据分类id查找菜品和对应口味
     * @param categoryId
     * @return
     */
    List<DishVO> getDishWithFlavorByCategoryId(Long categoryId);

    /**
     * 根据状态查询菜品个数
     * @param status
     * @return
     */
    @Select(value = "select count(id) from dish where status = #{status}")
    Integer dishCountByStatus(Integer status);
}
