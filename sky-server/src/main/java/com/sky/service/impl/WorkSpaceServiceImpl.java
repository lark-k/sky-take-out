package com.sky.service.impl;

import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.entity.Orders;
import com.sky.mapper.DishMapper;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.WorkSpaceService;
import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/31 20:16
 */
@Service
@Slf4j
public class WorkSpaceServiceImpl implements WorkSpaceService {
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private DishMapper dishMapper;
    @Resource
    private SetmealMapper setmealMapper;

    /**
     * 查询今日运营数据
     *
     * @param begin
     * @param end
     * @return
     */
    @Override
    public BusinessDataVO getBusinessData(LocalDateTime begin, LocalDateTime end) {
        Map map = new HashMap();
        map.put("begin",begin);
        map.put("end",end);
        // 订单总数
        Integer totalOrderCount = orderMapper.getOrderCount(map);
        if (totalOrderCount == null){
            totalOrderCount = 0;
        }
        map.put("status", Orders.COMPLETED);
        // 营业额
        Double turnover = orderMapper.getAmount(map);
        if (turnover == null){
            turnover = 0.0;
        }
        // 有效订单数
        Integer validOrderCount = orderMapper.getOrderCount(map);
        if (validOrderCount == null){
            validOrderCount = 0;
        }
        // 订单完成率
        Double orderCompletionRate = Double.valueOf(validOrderCount) / totalOrderCount;
        if (totalOrderCount == 0 || orderCompletionRate == null){
            orderCompletionRate = 0.0;
        }
        // 平均客单价
        Double unitPrice = turnover / validOrderCount;
        if(validOrderCount == 0 || unitPrice == null){
            unitPrice = 0.0;
        }
        // 新增用户数量
        Integer newUsers = userMapper.getUserNumber(map);
        if (newUsers == null){
            newUsers = 0;
        }
        return BusinessDataVO.builder()
                .turnover(turnover)
                .validOrderCount(validOrderCount)
                .orderCompletionRate(orderCompletionRate)
                .unitPrice(unitPrice)
                .newUsers(newUsers)
                .build();
    }

    /**
     * 工作台查看订单管理数据
     * @return
     */
    @Override
    public OrderOverViewVO overviewOrders() {
        Map map = new HashMap();
        // 全部订单
        Integer allOrders = orderMapper.getOrderCount(map);
        // 已取消订单
        map.put("status",Orders.CANCELLED);
        Integer cancelledOrders = orderMapper.getOrderCount(map);
        // 已完成数量
        map.put("status",Orders.COMPLETED);
        Integer completedOrders = orderMapper.getOrderCount(map);
        // 待派送数量
        map.put("status",Orders.CONFIRMED);
        Integer deliveredOrders = orderMapper.getOrderCount(map);
        // 待接单
        map.put("status",Orders.TO_BE_CONFIRMED);
        Integer waitingOrders = orderMapper.getOrderCount(map);
        return OrderOverViewVO.builder()
                .allOrders(allOrders)
                .cancelledOrders(cancelledOrders)
                .completedOrders(completedOrders)
                .deliveredOrders(deliveredOrders)
                .waitingOrders(waitingOrders)
                .build();
    }

    /**
     * 工作台查看菜品总览数据
     * @return
     */
    @Override
    public DishOverViewVO dishOverView() {
        // 起售菜品数量
        Integer sold = dishMapper.dishCountByStatus(StatusConstant.ENABLE);
        // 停售菜品数量
        Integer discontinued = dishMapper.dishCountByStatus(StatusConstant.DISABLE);
        return DishOverViewVO.builder()
                .sold(sold)
                .discontinued(discontinued)
                .build();
    }

    /**
     * 工作台查看套餐总览数据
     * @return
     */
    @Override
    public SetmealOverViewVO overviewSetmeals() {
        Integer sold = setmealMapper.setmealCountByStatus(StatusConstant.ENABLE);
        Integer discontinued = setmealMapper.setmealCountByStatus(StatusConstant.DISABLE);
        return SetmealOverViewVO.builder()
                .sold(sold)
                .discontinued(discontinued)
                .build();
    }
}
