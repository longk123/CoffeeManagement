package com.example.demo.repository;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, String> {

    // Kiểm tra xem employeeId đã tồn tại chưa
    boolean existsByEmployeeId(String employeeId);
    Employee findByEmployeeId(String employeeId);
}
