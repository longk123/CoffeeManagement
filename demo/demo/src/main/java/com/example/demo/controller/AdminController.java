package com.example.demo.controller;

import com.example.demo.model.Admin;
import com.example.demo.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // API đăng nhập cho Admin
    @PostMapping("/login")
    public ResponseEntity<String> loginAdmin(@RequestBody Admin loginDetails) {
        // Gọi service để kiểm tra thông tin đăng nhập
        String result = adminService.loginAdmin(loginDetails);

        if (result.equals("Login successful!")) {
            return ResponseEntity.status(HttpStatus.OK).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(result);
        }
    }

    // API cập nhật thông tin của Admin
    @PutMapping("/{adminId}")
    public ResponseEntity<String> updateAdmin(@PathVariable String adminId, @RequestBody Admin updatedAdmin) {
        // Gọi service để cập nhật thông tin
        String result = adminService.updateAdmin(adminId, updatedAdmin);

        if (result.equals("Admin updated successfully!")) {
            return ResponseEntity.ok(result);  // Trả về 200 OK nếu cập nhật thành công
        } else {
            return ResponseEntity.status(400).body(result);  // Trả về 400 nếu có lỗi
        }
    }

    // API lấy thông tin của admin dựa vào admin_id
    @GetMapping("/get/{adminId}")
    public ResponseEntity<Object> getAdminById(@PathVariable String adminId) {
        try {
            // Gọi service để tìm admin theo admin_id
            Admin admin = adminService.findAdminById(adminId);

            if (admin != null) {
                // Trả về thông tin admin nếu tìm thấy
                return ResponseEntity.ok(admin);
            } else {
                // Trả về lỗi 404 nếu không tìm thấy
                return ResponseEntity.status(404).body("Admin with ID " + adminId + " not found");
            }
        } catch (Exception e) {
            // Log lỗi chi tiết
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
        }
    }

        // API trả về danh sách tất cả admin
        @GetMapping("/list")
        public ResponseEntity<List<Admin>> getAllAdmins() {
            List<Admin> adminList = adminService.getAllAdmins();

            if (adminList.isEmpty()) {
                return ResponseEntity.noContent().build();  // Trả về 204 nếu không có admin nào
            }

            return ResponseEntity.ok(adminList);  // Trả về danh sách admin dưới dạng JSON
        }
    }
