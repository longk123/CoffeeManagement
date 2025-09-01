package com.example.demo.service;

import com.example.demo.model.Admin;
import com.example.demo.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    // Đăng nhập Admin
    public String loginAdmin(Admin loginDetails) {
        // Kiểm tra xem admin_id có tồn tại trong cơ sở dữ liệu không
        Admin admin = adminRepository.findByAdminId(loginDetails.getAdminId());

        if (admin == null) {
            return "Error: Admin not found!";
        }

        // Kiểm tra mật khẩu
        if (admin.getPassword().equals(loginDetails.getPassword())) {
            return "Login successful!";
        } else {
            return "Error: Incorrect password!";
        }
    }

    // Cập nhật thông tin Admin theo admin_id
    public String updateAdmin(String adminId, Admin updatedAdmin) {
        // Kiểm tra xem adminId có tồn tại trong cơ sở dữ liệu không
        Admin existingAdmin = adminRepository.findByAdminId(adminId);

        if (existingAdmin == null) {
            return "Error: Admin not found!";
        }

        // Cập nhật thông tin admin
        existingAdmin.setName(updatedAdmin.getName());  // Cập nhật name
        existingAdmin.setPhone(updatedAdmin.getPhone());  // Cập nhật phone
        existingAdmin.setImg(updatedAdmin.getImg());  // Cập nhật img

        // Lưu lại thay đổi
        adminRepository.save(existingAdmin);

        return "Admin updated successfully!";
    }

    // Tìm admin theo admin_id
    public Admin findAdminById(String adminId) {
        return adminRepository.findById(adminId).orElse(null);  // Trả về admin nếu tìm thấy, nếu không trả về null
    }

    // Lấy danh sách tất cả admin từ cơ sở dữ liệu
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
}
