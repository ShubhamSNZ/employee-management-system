package com.ems.service;

import java.util.List;

import com.ems.dto.request.EmployeeRequest;
import com.ems.dto.response.EmployeeResponse;

public interface EmployeeService {
	EmployeeResponse createEmployee(EmployeeRequest request);

    EmployeeResponse getEmployeeById(Long id);
    
    List<EmployeeResponse> getAllEmployees();
    
    List<EmployeeResponse> searchEmployeesByName(String name);

    List<EmployeeResponse> getEmployeesByDepartment(String departmentName);

    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

    void deleteEmployee(Long id);
}
