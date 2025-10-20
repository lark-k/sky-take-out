package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.result.Result;
import com.sky.service.DishService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/20 22:52
 */
@Api(tags = "菜品相关接口")
@RestController
@RequestMapping(value = "/admin/dish")
public class DishController {
    @Resource
    DishService dishService;

    /**
     * 新增菜品和口味
     *
     * @param dishDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "新增菜品和口味")
    public Result saveDishAndFlavor(@RequestBody DishDTO dishDTO) {
        dishService.saveDishAndFlavor(dishDTO);
        return Result.success();
    }
}
