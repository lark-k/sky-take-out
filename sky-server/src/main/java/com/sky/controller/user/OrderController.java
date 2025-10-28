package com.sky.controller.user;

import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.vo.OrderSubmitVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/28 23:33
 */
@Api(tags = "C端订单相关接口")
@RequestMapping(value = "/user/order")
@Slf4j
@RestController(value = "userOrderController")
public class OrderController {
    @Resource
    private OrderService orderService;

    /**
     * 用户端提交订单
     *
     * @return
     */
    @ApiOperation(value = "提交订单")
    @PostMapping(value = "/submit")
    public Result<OrderSubmitVO> submitOrder(@RequestBody OrdersSubmitDTO ordersSubmitDTO) {
        log.info("ordersSubmitDTO = {}",ordersSubmitDTO);
        OrderSubmitVO orderSubmitVO = orderService.submitOrder(ordersSubmitDTO);
        return Result.success(orderSubmitVO);
    }
}
