package com.ems.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartmentName(String departmentName);

    List<Employee> findByNameContainingIgnoreCase(String name);

    @Query("""
        SELECT e FROM Employee e
        JOIN FETCH e.department
    """)
    List<Employee> findAllWithDepartment();

    @Query("""
        SELECT e FROM Employee e
        JOIN FETCH e.department
        WHERE e.id = :id
    """)
    Optional<Employee> findByIdWithDepartment(@Param("id") Long id);
    

    @Query("""
        SELECT e FROM Employee e
        JOIN FETCH e.department
        WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))
    """)
    List<Employee> searchByNameFetchDepartment(@Param("name") String name);

    @Query("""
        SELECT e FROM Employee e
        JOIN FETCH e.department
        WHERE LOWER(e.department.name) = LOWER(:dept)
    """)
    List<Employee> findByDepartmentFetch(@Param("dept") String dept);
}
