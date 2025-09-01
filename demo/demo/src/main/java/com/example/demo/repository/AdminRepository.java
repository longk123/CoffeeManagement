package com.example.demo.repository;

import com.example.demo.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, String> {

    // Tìm Admin theo adminId
    Admin findByAdminId(String adminId);
    boolean existsByAdminId(String adminId);  // Kiểm tra sự tồn tại của adminId
}
