package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    @Column(name = "employee_id")
    private String employeeId;  // Để người dùng gán giá trị thủ công

    private String name;
    private String password;

    @Column(name = "phone")
    private String phone;  // Thay đổi kiểu từ long thành String

    @Column(name = "img")
    private String img;  // Trường để lưu đường dẫn ảnh (hoặc tên ảnh)

    // Constructor mặc định
    public Employee() {
    }

    // Constructor với tất cả các trường
    public Employee(String employeeId, String name, String password, String phone, String img) {
        this.employeeId = employeeId;
        this.name = name;
        this.password = password;
        this.phone = phone;
        this.img = img;
    }

    // Getters and Setters

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
