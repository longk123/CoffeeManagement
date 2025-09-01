package com.example.demo.service;

import com.example.demo.model.DeletedTablenumber;
import com.example.demo.model.TableManagement;
import com.example.demo.repository.DeletedTablenumberRepository;
import com.example.demo.repository.TableManagementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class TableManagementService {

    @Autowired
    private TableManagementRepository tableManagementRepository;

    public String toggleTableState(String tablenumber) {
        Optional<TableManagement> table = tableManagementRepository.findByTablenumber(tablenumber);

        if (table.isPresent()) {
            TableManagement tableManagement = table.get();
            if ("Đang trống".equals(tableManagement.getState())) {
                tableManagement.setState("Đang sử dụng");
            } else if ("Đang sử dụng".equals(tableManagement.getState())) {
                tableManagement.setState("Đang trống");
            }
            tableManagementRepository.save(tableManagement);
            return "State updated successfully";
        } else {
            return "Table not found";
        }
    }
    @Autowired
    private DeletedTablenumberRepository deletedTablenumberRepository;

    // Thêm một bàn mới
    public TableManagement addTable(TableManagement tableManagement) {
        // Kiểm tra xem có số tablenumber đã bị xóa không
        Optional<DeletedTablenumber> deletedTablenumber = deletedTablenumberRepository.findTopByOrderByTablenumberAsc();

        Long nextTablenumber;

        if (deletedTablenumber.isPresent()) {
            // Tái sử dụng số tablenumber đã xóa
            nextTablenumber = deletedTablenumber.get().getTablenumber();
            tableManagement.setTablenumber("Bàn " + nextTablenumber);
            // Sau khi sử dụng lại, xóa số bàn khỏi bảng DeletedTablenumbers
            deletedTablenumberRepository.delete(deletedTablenumber.get());
        } else {
            // Nếu không có số đã xóa, tạo số bàn mới
            nextTablenumber = tableManagementRepository.count() + 1;
            tableManagement.setTablenumber("Bàn " + nextTablenumber);
        }

        // Kiểm tra xem tablenumber có bị trùng lặp không
        Optional<TableManagement> existingTable = tableManagementRepository.findByTablenumber(tableManagement.getTablenumber());
        if (existingTable.isPresent()) {
            throw new IllegalArgumentException("Tablenumber " + tableManagement.getTablenumber() + " already exists.");
        }

        return tableManagementRepository.save(tableManagement);
    }

    // Xóa bàn và lưu lại tablenumber đã xóa (dựa trên tablenumber)
    public void deleteTableByTablenumber(String tablenumber) {
        // Tìm bàn theo tablenumber
        Optional<TableManagement> table = tableManagementRepository.findByTablenumber(tablenumber);

        if (table.isPresent()) {
            // Lấy số tablenumber để lưu vào DeletedTablenumbers
            Long tablenumberToDelete = Long.parseLong(tablenumber.split(" ")[1]);
            DeletedTablenumber deletedTablenumber = new DeletedTablenumber();
            deletedTablenumber.setTablenumber(tablenumberToDelete);

            // Lưu số bàn đã xóa vào bảng DeletedTablenumbers
            deletedTablenumberRepository.save(deletedTablenumber);

            // Xóa bản ghi khỏi bảng chính
            tableManagementRepository.delete(table.get());
        } else {
            throw new IllegalArgumentException("Table with tablenumber " + tablenumber + " not found.");
        }
    }
}
