package com.example.demo.controller;

import com.example.demo.dto.InvoiceRequest;
import com.example.demo.model.Invoice;
import com.example.demo.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    // API thêm hóa đơn với dữ liệu dưới dạng JSON
    @PostMapping("/add")
    public Invoice addInvoice(@RequestBody InvoiceRequest invoiceRequest) {
        return invoiceService.addInvoice(
                invoiceRequest.getCheckin(),
                invoiceRequest.getCheckout(),
                invoiceRequest.getUserid(),
                invoiceRequest.getTablenumber(),
                invoiceRequest.getTotalPrice(),
                invoiceRequest.getSum(),
                invoiceRequest.getDiscount()
        );
    }

    @PostMapping("/insert")
    public String insertInvoiceDetails(@RequestParam String userid, @RequestParam int invoiceid) {
        try {
            // Gọi service để insert nhiều bản ghi dựa trên userid và invoiceid
            invoiceService.insertInvoiceDetails(userid, invoiceid);
            return "Invoice details inserted successfully";
        } catch (Exception e) {
            return "Error inserting invoice details: " + e.getMessage();
        }
    }
}
