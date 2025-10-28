package com.sky.service;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 0:34
 */
public interface ShoppingCartService {
    /**
     * 增加购物车
     * @param shoppingCartDTO
     */
    void add(ShoppingCartDTO shoppingCartDTO);

    /**
     * 查看购物车
     * @return
     */
    List<ShoppingCart> showShoppingCart(Long userId);

    /**
     * 清空购物车
     * @param userId
     */
    void cleanShoppingCart(Long userId);

    /**
     * 删除购物车中的某一个菜品/套餐
     * @param shoppingCartDTO
     */
    void subShoppingCart(ShoppingCartDTO shoppingCartDTO);
}
