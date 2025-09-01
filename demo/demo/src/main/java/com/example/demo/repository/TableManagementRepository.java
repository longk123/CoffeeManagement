package com.example.demo.repository;

import com.example.demo.model.TableManagement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TableManagementRepository extends JpaRepository<TableManagement, Long> {
    Optional<TableManagement> findByTablenumber(String tablenumber);
}
