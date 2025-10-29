package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 10:49
 */
@Mapper
public interface ShoppingCartMapper {
    /**
     * 查询菜品/套餐/口味是否在购物车中已经存在
     * @param shoppingCart
     * @return
     */
    ShoppingCart list(ShoppingCart shoppingCart);

    /**
     * 增加购物车
     * @param shoppingCart
     */
    void insert(ShoppingCart shoppingCart);

    /**
     * 根据购物车id更新数量(+1)
     * @param id
     */
    void updateNumberById(Long id);

    /**
     * 查看购物车
     * @param userId
     * @return
     */
    @Select(value = "select * from shopping_cart where user_id = #{userId}")
    List<ShoppingCart> show(Long userId);

    /**
     * 根据用户id清空购物车
     * @param userId
     */
    @Delete(value = "delete from shopping_cart where user_id = #{userId}")
    void cleanByUserId(Long userId);

    /**
     * 删除购物车中的某一个菜品/套餐
     * @param shoppingCart
     */
    void sub(ShoppingCart shoppingCart);

    /**
     * 根据购物车id更新数量(-1)
     */
    @Update(value = "update shopping_cart set number=number-1 where id = #{id}")
    void subNumber(Long id);

    /**
     * 批量增加购物车，用于再来一单
     * @param shoppingCarts
     */
    void bantchInsert(List<ShoppingCart> shoppingCarts);
}
