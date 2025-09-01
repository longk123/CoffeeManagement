package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Đăng ký nhân viên
    public String registerEmployee(Employee employee) {
        // Kiểm tra xem employeeId đã tồn tại chưa
        if (employeeRepository.existsByEmployeeId(employee.getEmployeeId())) {
            return "Error: Employee ID already exists.";
        }

        // Lưu thông tin nhân viên vào cơ sở dữ liệu
        try {
            employeeRepository.save(employee);
            return "Employee registered successfully!";
        } catch (Exception e) {
            return "Error registering employee: " + e.getMessage();
        }
    }

    // Đăng nhập nhân viên
    public String loginEmployee(Employee loginDetails) {
        // Kiểm tra xem employee_id có tồn tại trong cơ sở dữ liệu không
        Employee employee = employeeRepository.findByEmployeeId(loginDetails.getEmployeeId());

        if (employee == null) {
            return "Error: Employee not found!";
        }

        // Kiểm tra mật khẩu
        if (employee.getPassword().equals(loginDetails.getPassword())) {
            return "Login successful!";
        } else {
            return "Error: Incorrect password!";
        }
    }

    // Cập nhật thông tin Employee theo employee_id
    public String updateEmployee(String employeeId, Employee updatedEmployee) {
        // Kiểm tra xem employeeId có tồn tại trong cơ sở dữ liệu không
        Employee existingEmployee = employeeRepository.findByEmployeeId(employeeId);

        if (existingEmployee == null) {
            return "Error: Employee not found!";
        }

        // Cập nhật thông tin employee
        existingEmployee.setName(updatedEmployee.getName());  // Cập nhật name
        existingEmployee.setPhone(updatedEmployee.getPhone());  // Cập nhật phone
        existingEmployee.setImg(updatedEmployee.getImg());  // Cập nhật img

        // Lưu lại thay đổi
        employeeRepository.save(existingEmployee);

        return "Employee updated successfully!";
    }

    // Hàm xóa nhân viên dựa vào employeeId
    public boolean deleteEmployeeById(String employeeId) {
        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            return true;
        }
        return false; // Trả về false nếu không tìm thấy employeeId
    }
}
