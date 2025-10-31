package com.sky.service;

import com.sky.dto.*;
import com.sky.result.PageResult;
import com.sky.vo.*;

import java.time.LocalDate;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 23:38
 */
public interface OrderService {
    /**
     * 用户端提交订单
     * @param ordersSubmitDTO
     * @return
     */
    OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO);

    /**
     * 订单支付成功
     * @param ordersPaymentDTO
     */
    void paySuccess(OrdersPaymentDTO ordersPaymentDTO);

    /**
     * 分页查询历史订单
     * @param page
     * @param pageSize
     * @param status
     * @return
     */
    PageResult pageQueryHistoryOrder(Integer page, Integer pageSize, Integer status);

    /**
     * 根据订单id查询订单详情
     * @param id
     * @return
     */
    OrderVO getOrderDetailByOrderId(Long id);

    /**
     * 取消订单
     * @param id
     */
    void cancelOrder(Long id);

    /**
     * 再来一单
     * @param id
     */
    void getOneAgain(Long id);

    /**
     * 管理端订单条件分页查询
     * @param ordersPageQueryDTO
     * @return
     */
    PageResult pageQueryOnAdmin(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 获取各个状态的订单数量
     * @return
     */
    OrderStatisticsVO getOrderStatistics();

    /**
     * 接单
     * @param ordersConfirmDTO
     */
    void confirmOrder(OrdersConfirmDTO ordersConfirmDTO);

    /**
     * 拒单
     * @param ordersRejectionDTO
     */
    void rejectOrder(OrdersRejectionDTO ordersRejectionDTO);

    /**
     * 管理端取消订单
     * @param ordersCancelDTO
     */
    void cancelOrder(OrdersCancelDTO ordersCancelDTO);

    /**
     * 派送订单
     * @param id
     */
    void delivery(Long id);

    /**
     * 完成订单
     * @param id
     */
    void complete(Long id);

    /**
     * 用户催单
     * @param id
     */
    void reminder(Long id);

    /**
     * 营业额统计
     * @param begin
     * @param end
     * @return
     */
    TurnoverReportVO getTurnoverReport(LocalDate begin, LocalDate end);

    /**
     * 订单统计
     * @param begin
     * @param end
     * @return
     */
    OrderReportVO orderStatistics(LocalDate begin, LocalDate end);

    /**
     * 商品销量top10
     * @param begin
     * @param end
     * @return
     */
    SalesTop10ReportVO salesTop10Report(LocalDate begin, LocalDate end);
}
