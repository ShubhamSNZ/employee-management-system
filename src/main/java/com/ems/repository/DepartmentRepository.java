package com.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ems.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

//    Optional<Department> findByName(String name);
}