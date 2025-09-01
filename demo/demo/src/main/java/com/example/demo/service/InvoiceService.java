package com.example.demo.service;

import com.example.demo.model.Invoice;
import com.example.demo.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    public Invoice addInvoice(String checkin, String checkout, String userid, String tablenumber,
                              Double totalPrice, Double sum, Double discount) {

        Invoice invoice = new Invoice();
        invoice.setCheckin(checkin);
        invoice.setCheckout(checkout);
        invoice.setUserid(userid);
        invoice.setTablenumber(tablenumber);
        invoice.setTotalPrice(totalPrice);
        invoice.setSum(sum);
        invoice.setDiscount(discount);
        invoice.setCreateAt(LocalDate.now());

        return invoiceRepository.save(invoice);  // Lưu vào cơ sở dữ liệu và trả về bản ghi mới
    }
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertInvoiceDetails(String userid, int invoiceid) {
        // Gọi function insert_invoice_details của PostgreSQL để insert nhiều bản ghi
        String sql = "SELECT public.insert_invoice_details(?, ?)";

        // Gọi function với các tham số là userid và invoiceid
        jdbcTemplate.update(sql, userid, invoiceid);
    }

}
