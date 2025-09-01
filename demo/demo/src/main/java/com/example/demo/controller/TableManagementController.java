package com.example.demo.controller;

import com.example.demo.model.TableManagement;
import com.example.demo.service.TableManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tables")
public class TableManagementController {

    @Autowired
    private TableManagementService tableManagementService;

    @PostMapping("/toggle-state/{tablenumber}")
    public String toggleTableState(@PathVariable String tablenumber) {
        return tableManagementService.toggleTableState(tablenumber);
    }

    // API để thêm bàn mới
    @PostMapping("/add")
    public TableManagement addTable(@RequestBody TableManagement tableManagement) {
        return tableManagementService.addTable(tableManagement);
    }

    // API xóa bàn theo tablenumber
    @DeleteMapping("/delete-by-tablenumber/{tablenumber}")
    public void deleteTableByTablenumber(@PathVariable String tablenumber) {
        tableManagementService.deleteTableByTablenumber(tablenumber);
    }
}
