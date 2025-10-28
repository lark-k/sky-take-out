package com.sky.service;

import com.sky.dto.ShoppingCartDTO;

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
}
