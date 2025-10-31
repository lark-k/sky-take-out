package com.sky.service.impl;

import com.sky.entity.Orders;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.WorkSpaceService;
import com.sky.vo.BusinessDataVO;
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
}
