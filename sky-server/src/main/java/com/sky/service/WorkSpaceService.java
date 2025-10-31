package com.sky.service;

import com.sky.vo.BusinessDataVO;

import java.time.LocalDateTime;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/31 20:16
 */
public interface WorkSpaceService {
    /**
     * 查询今日运营数据
     * @param begin
     * @param end
     * @return
     */
    BusinessDataVO getBusinessData(LocalDateTime begin, LocalDateTime end);
}
