package com.example.demo.service;

import com.example.demo.model.InvoiceDetail;
import com.example.demo.repository.InvoiceDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InvoiceDetailService {

    @Autowired
    private InvoiceDetailRepository invoiceDetailRepository;

    public InvoiceDetail addInvoiceDetail(Long invoiceid, Double price, String drinkname, Integer quantity) {

        InvoiceDetail invoiceDetail = new InvoiceDetail();
        invoiceDetail.setInvoiceid(invoiceid);
        invoiceDetail.setPrice(price);
        invoiceDetail.setDrinkname(drinkname);
        invoiceDetail.setQuantity(quantity);

        return invoiceDetailRepository.save(invoiceDetail);  // Lưu vào cơ sở dữ liệu và trả về bản ghi mới
    }
}
