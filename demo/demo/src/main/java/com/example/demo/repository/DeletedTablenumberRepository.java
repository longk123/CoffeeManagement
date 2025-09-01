package com.example.demo.repository;

import com.example.demo.model.DeletedTablenumber;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeletedTablenumberRepository extends JpaRepository<DeletedTablenumber, Long> {
    Optional<DeletedTablenumber> findTopByOrderByTablenumberAsc();  // Lấy số tablenumber nhỏ nhất đã bị xóa
}
