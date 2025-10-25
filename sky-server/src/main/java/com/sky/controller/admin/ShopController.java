package com.sky.controller.admin;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/25 19:40
 */
@RequestMapping(value = "/admin/shop")
@Api(tags = "店铺相关接口")
@RestController(value = "adminShopController")
@Slf4j
public class ShopController {

    /**
     * 注入RedisTemplate，用于操作redis
     */
    @Resource
    private RedisTemplate redisTemplate;
    private static final String KEY = "SHOP_STATUS";

    /**
     * 管理端获取店铺状态
     *
     * @return
     */
    @ApiOperation(value = "获取店铺状态")
    @GetMapping(value = "/status")
    public Result<Integer> getShopStatus() {
        Integer status = (Integer) redisTemplate.opsForValue().get(KEY);
        log.info("当前店铺状态：{}", status == 1 ? "营业中" : "打样中");
        return Result.success(status);
    }

    /**
     * 修改店铺状态
     *
     * @param status
     * @return
     */
    @ApiOperation(value = "修改店铺状态")
    @PutMapping(value = "/{status}")
    public Result setShopStatus(@PathVariable(value = "status") Integer status) {
        redisTemplate.opsForValue().set(KEY, status);
        return Result.success();
    }
}
