package com.example.demo.controller;

import com.example.demo.dto.InvoiceDetailRequest;
import com.example.demo.model.InvoiceDetail;
import com.example.demo.service.InvoiceDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/invoicedetail")
public class InvoiceDetailController {

    @Autowired
    private InvoiceDetailService invoiceDetailService;

    // API để thêm invoice detail vào bảng invoicedetail
    @PostMapping("/add")
    public InvoiceDetail addInvoiceDetail(@RequestBody InvoiceDetailRequest invoiceDetailRequest) {
        return invoiceDetailService.addInvoiceDetail(invoiceDetailRequest.getInvoiceid(),
                invoiceDetailRequest.getPrice(),
                invoiceDetailRequest.getDrinkname(),
                invoiceDetailRequest.getQuantity());
    }
}
