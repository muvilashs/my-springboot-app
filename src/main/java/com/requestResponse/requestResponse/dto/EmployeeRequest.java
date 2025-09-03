package com.requestResponse.requestResponse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {
    private String empName;
    private Integer empDept;
    private String empDesignation;
}
