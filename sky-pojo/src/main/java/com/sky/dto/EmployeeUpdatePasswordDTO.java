package com.sky.dto;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/18 23:00
 */
@ApiModel(value = "员工修改密码的数据模型")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeUpdatePasswordDTO {
    private Long empId;
    private String newPassword;
    private String oldPassword;

}
