package com.sky.mapper;

import com.sky.entity.OrderDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 23:53
 */
@Mapper
public interface OrderDetailMapper {
    /**
     * 批量插入orderDetail表
     * @param orderDetails
     */
    void batchInsert(List<OrderDetail> orderDetails);

    /**
     * 根据订单id获取订单明细数据
     * @param id
     * @return
     */
    List<OrderDetail> getByOrderId(Long id);
}
