package com.springBoot_Rest_Api.Rest_Api.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeDto {
    private Integer id;
    private String name;
    private String department;
    private boolean isActive;
}
