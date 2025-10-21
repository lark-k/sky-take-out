package com.sky.service.impl;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/20 22:55
 */
@Service
public class DishServiceImpl implements DishService {
    @Resource
    DishMapper dishMapper;
    @Resource
    DishFlavorMapper dishFlavorMapper;
    /**
     * 新增菜品和口味
     * @param dishDTO
     */
    @Override
    @Transactional      // 由于操作了多张表，所以要开启事务！！！！！！
    public void saveDishAndFlavor(DishDTO dishDTO) {
        Dish dish = new Dish();
        // 将dto转换为JavaBean
        BeanUtils.copyProperties(dishDTO,dish);
        // 向菜品表中插入一条数据
        dishMapper.insert(dish);
        /* useGeneratedKeys="true" keyProperty="id"
            插入菜品后将主键id返回给dish对象的id属性，
            便于插入菜品口味表时设置该口味对应的dish_id
         */
        Long dishId = dish.getId();
        // 获取前端传来的多种口味8
        List<DishFlavor> flavors = dishDTO.getFlavors();
        if(flavors != null && flavors.size() > 0){  // 菜品口味不为空时向口味表批量增加数据
            // 批量向菜品口味表中插入多条数据
            for (DishFlavor flavor : flavors) {
                flavor.setDishId(dishId);   // 设置该口味对应的菜品id
            }
            dishFlavorMapper.batchInsert(flavors);  // 将口味集合通过数据库批量插入
        }
    }

    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */
    @Override
    public List<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        // 由于dish表中没有categoryName，所以要根据categoryId查找category表获得categoryName
        List<DishVO> dishes = dishMapper.pageQuery(dishPageQueryDTO);
        return dishes;
    }

}
