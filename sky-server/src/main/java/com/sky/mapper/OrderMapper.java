package com.sky.mapper;

import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 23:52
 */
@Mapper
public interface OrderMapper {
    /**
     * 插入order表
     * @param orders
     */
    void insert(Orders orders);
}
