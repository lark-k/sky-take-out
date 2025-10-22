package com.sky.controller.admin;

import com.sky.dto.SetmealDTO;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import com.sky.vo.SetmealVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/22 0:37
 */
@Api(tags = "套餐相关接口")
@RestController
@RequestMapping(value = "/admin/setmeal")
public class SetmealController {
    @Resource
    private SetmealService setMealService;

    /**
     * 根据id查询套餐
     * @param id
     * @return
     */
    @ApiOperation(value = "根据id查询套餐")
    @GetMapping(value = "/{id}")
    public Result<SetmealVO> getById(@PathVariable(value = "id") Long id) {
        SetmealVO setmealVO = setMealService.getById(id);
        return Result.success(setmealVO);
    }

    /**
     * 增加套餐信息
     * @return
     */
    @PostMapping
    @ApiOperation(value = "增加套餐")
    public Result saveSetMeal(@RequestBody SetmealDTO setmealDTO){
        setMealService.saveSetMeal(setmealDTO);
        return Result.success();
    }
}
