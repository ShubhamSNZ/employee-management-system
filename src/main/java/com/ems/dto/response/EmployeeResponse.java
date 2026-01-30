package com.ems.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeResponse {
	private Integer id;
    private String name;
    private String email;
    private Double salary;

    private Integer departmentId;
    private String departmentName;
}
