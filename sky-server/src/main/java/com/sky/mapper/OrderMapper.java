package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.GoodsSalesDTO;
import com.sky.dto.OrdersPageQueryDTO;
import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 23:52
 */
@Mapper
public interface OrderMapper {
    /**
     * 插入order表
     *
     * @param orders
     */
    void insert(Orders orders);

    /**
     * 根据订单号查询订单
     *
     * @param orderNumber
     * @return
     */
    @Select(value = "select * from orders where number = #{orderNumber}")
    Orders getByorderNumber(String orderNumber);

    /**
     * 根据订单id修改订单信息
     *
     * @param orders
     */
    void update(Orders orders);

    /**
     * 分页查询历史订单
     *
     * @param ordersPageQueryDTO
     * @return
     */
    Page<Orders> pageQuery(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 根据订单id查找订单信息
     *
     * @param id
     * @return
     */
    @Select(value = "select * from orders where id = #{id}")
    Orders getByOrderId(Long id);

    /**
     * 获取待接单数量
     *
     * @return
     */
    Integer getToBeConfirmed();

    /**
     * 获取待派送数量
     *
     * @return
     */
    Integer getConfirmed();

    /**
     * 获取派送中数量
     *
     * @return
     */
    Integer getDeliveryInProgress();

    /**
     * 根据订单状态和下单时间查找订单
     * @param status
     * @param time
     * @return
     */
    @Select(value = "select * from orders where status = #{status} and order_time < #{time}")
    List<Orders> getByStatusWithOrderTime(Integer status, LocalDateTime time);

    /**
     * 营业额
     * @param map
     * @return
     */
    Double getAmount(Map map);

    /**
     * 订单统计
     * @param map
     * @return
     */
    Integer getOrderCount(Map map);

    /**
     * 商品top10统计
     * @param map
     * @return
     */
    List<GoodsSalesDTO> getTop10(Map map);
}
