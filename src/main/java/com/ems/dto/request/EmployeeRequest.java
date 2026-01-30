package com.ems.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeRequest {
	private String name;
    private String email;
    private Double salary;
    private Long departmentId;

}
