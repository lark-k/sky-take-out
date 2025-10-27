package com.sky.service.impl;

import com.sky.constant.MessageConstant;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.entity.Setmeal;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealDishMapper;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
    @Resource
    SetmealDishMapper setmealDishMapper;
    @Resource
    private RedisTemplate redisTemplate;

    /**
     * 新增菜品和口味
     *
     * @param dishDTO
     */
    @Override
    @Transactional(rollbackFor = Exception.class)      // 由于操作了多张表，所以要开启事务！！！！！！
    public void saveDishAndFlavor(DishDTO dishDTO) {
        Dish dish = new Dish();
        // 将dto转换为JavaBean
        BeanUtils.copyProperties(dishDTO, dish);
        // 向菜品表中插入一条数据
        dishMapper.insert(dish);
        /* useGeneratedKeys="true" keyProperty="id"
            插入菜品后将主键id返回给dish对象的id属性，
            便于插入菜品口味表时设置该口味对应的dish_id
         */
        Long dishId = dish.getId();
        // 获取前端传来的多种口味8
        List<DishFlavor> flavors = dishDTO.getFlavors();
        // 菜品口味不为空时向口味表批量增加数据
        if (flavors != null && flavors.size() > 0) {
            // 批量向菜品口味表中插入多条数据
            for (DishFlavor flavor : flavors) {
                // 设置该口味对应的菜品id
                flavor.setDishId(dishId);
            }
            // 将口味集合通过数据库批量插入
            dishFlavorMapper.batchInsert(flavors);
        }
        // 删除缓存
        deleteCache("dish_*");
    }

    /**
     * 菜品分页查询
     *
     * @param dishPageQueryDTO
     * @return
     */
    @Override
    public List<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        // 由于dish表中没有categoryName，所以要根据categoryId查找category表获得categoryName
        List<DishVO> dishes = dishMapper.pageQuery(dishPageQueryDTO);
        return dishes;
    }

    /**
     * 批量删除菜品
     *
     * @param ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)      // 涉及多张表的操作，需要开启事务
    public void batchDelete(List<Long> ids) {
        // 0. 可以单条删除也可以批量删除
        // 1. 正在售卖的菜品不允许删除
        List<Dish> dishes = dishMapper.getById(ids);
        if (dishes.size() > 0 && dishes != null) {
            for (Dish dish : dishes) {
                // 正在售卖的菜品不允许删除
                if (dish.getStatus() == 1) {
                    throw new DeletionNotAllowedException(MessageConstant.DISH_ON_SALE);
                }
            }
        }
        // 2. 关联套餐的菜品不允许删除
        List<Long> setmealsId = setmealDishMapper.getByDishId(ids);
        // 菜品关联套餐，不允许删除
        if (setmealsId != null && setmealsId.size() > 0) {
            throw new DeletionNotAllowedException(MessageConstant.DISH_BE_RELATED_BY_SETMEAL);
        }
        // 3. 删除菜品
        dishMapper.delete(ids);
        // 4. 菜品删除后，对应的口味表中的数据也要删除
        dishFlavorMapper.delete(ids);
        // 删除缓存
        deleteCache("dish_*");
    }

    /**
     * 根据菜品id查找菜品信息
     *
     * @param id
     * @return
     */
    @Override
    public DishVO getById(Long id) {
        // 由于菜品表中没有口味信息，所以查询涉及级联查询
        DishVO dishVO = dishMapper.queryDishVO(id);
        return dishVO;
    }

    /**
     * 更新菜品和口味信息
     *
     * @param dishDTO
     */
    @Override
    @Transactional(rollbackFor = Exception.class)      // 多张表操作，增加事务管理
    public void updateDishWithFlavor(DishDTO dishDTO) {
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO, dish);
        // 1. 更新菜品基本信息
        dishMapper.update(dish);
        // 2. 更新口味信息（先将菜品口味删除，然后再增加新的菜品口味信息即可）
        List<Long> id = new ArrayList<>();
        id.add(dishDTO.getId());
        dishFlavorMapper.delete(id);
        List<DishFlavor> flavors = dishDTO.getFlavors();
        if (flavors != null && flavors.size() > 0) {
            for (DishFlavor flavor : flavors) {
                flavor.setDishId(dishDTO.getId());
            }
            dishFlavorMapper.batchInsert(flavors);
        }
        // 删除缓存
        deleteCache("dish_*");
    }

    /**
     * 设置菜品是否起售
     *
     * @param dish
     */
    @Override
    public void setDishStatus(Dish dish) {
        dishMapper.update(dish);
        deleteCache("dish_*");
    }

    /**
     * 根据分类id查找菜品
     *
     * @param categoryId
     * @return
     */
    @Override
    public List<Dish> getByCategoryId(Long categoryId) {
        List<Dish> dishes = dishMapper.getByCategoryId(categoryId);
        return dishes;
    }

    /**
     * 小程序端根据分类id查找菜品和对应口味
     *
     * @param categoryId
     * @return
     */
    @Override
    public List<DishVO> getDishWithFlavorByCategoryId(Long categoryId) {
        List<DishVO> dishVOS = null;
        // 构建key，用于存入redis
        String key = "dish_" + categoryId;
        // 查找redis中是否存在该缓存，如果存在则直接返回，不存在则加入到redis缓存中
        dishVOS = (List<DishVO>) redisTemplate.opsForValue().get(key);
        if (dishVOS != null && dishVOS.size() > 0) {
            return dishVOS;
        }
        // 查找数据库
        dishVOS = dishMapper.getDishWithFlavorByCategoryId(categoryId);
        redisTemplate.opsForValue().set(key, dishVOS);
        return dishVOS;
    }

    /**
     * 增删改操作需要删除redis缓存中的数据,保证与数据库中的数据一致性
     */
    private void deleteCache(String pattern) {
        Set keys = redisTemplate.keys(pattern);
        redisTemplate.delete(keys);
    }
}
