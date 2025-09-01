package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // API đăng ký nhân viên
    @PostMapping("/register")
    public ResponseEntity<String> registerEmployee(@RequestBody Employee employee) {
        // Kiểm tra tính hợp lệ của các trường bắt buộc
        if (employee.getEmployeeId() == null || employee.getEmployeeId().isEmpty() ||
                employee.getName() == null || employee.getName().isEmpty() ||
                employee.getPassword() == null || employee.getPassword().isEmpty() ||
                employee.getPhone() == null || employee.getPhone().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("All fields are required.");
        }

        // Gọi service để đăng ký nhân viên
        String result = employeeService.registerEmployee(employee);

        if (result.equals("Employee registered successfully!")) {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
    }

    // API đăng nhập nhân viên
    @PostMapping("/login")
    public ResponseEntity<String> loginEmployee(@RequestBody Employee loginDetails) {
        // Gọi service để kiểm tra thông tin đăng nhập
        String result = employeeService.loginEmployee(loginDetails);

        if (result.equals("Login successful!")) {
            return ResponseEntity.status(HttpStatus.OK).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(result);
        }
    }

    // API cập nhật thông tin của Employee
    @PutMapping("/{employeeId}")
    public ResponseEntity<String> updateEmployee(@PathVariable String employeeId, @RequestBody Employee updatedEmployee) {
        // Gọi service để cập nhật thông tin
        String result = employeeService.updateEmployee(employeeId, updatedEmployee);

        if (result.equals("Employee updated successfully!")) {
            return ResponseEntity.ok(result);  // Trả về 200 OK nếu cập nhật thành công
        } else {
            return ResponseEntity.status(400).body(result);  // Trả về 400 nếu có lỗi
        }
    }

    // API để xóa nhân viên dựa vào employee_id
    @DeleteMapping("/delete")
    public String deleteEmployee(@RequestParam String employeeId) {
        boolean result = employeeService.deleteEmployeeById(employeeId);
        if (result) {
            return "Nhân viên đã được xóa thành công.";
        } else {
            return "Không tìm thấy nhân viên với employee_id: " + employeeId;
        }
    }
}
