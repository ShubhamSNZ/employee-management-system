package com.ems.service;

import java.util.List;

import com.ems.dto.request.DepartmentRequest;
import com.ems.dto.response.DepartmentResponse;

public interface DepartmentService {
	DepartmentResponse createDepartment(DepartmentRequest request);

    List<DepartmentResponse> getAllDepartments();

    DepartmentResponse getDepartmentById(Long id);

    DepartmentResponse updateDepartment(Long id, DepartmentRequest request);

}
