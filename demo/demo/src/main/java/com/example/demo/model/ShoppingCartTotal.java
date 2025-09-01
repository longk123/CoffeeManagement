package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "shoppingcarttotal")
public class ShoppingCartTotal {

    @Id
    private String userid;  // Chọn cột userid làm khóa chính

    private Double total;
    private Double sum;
    private Double discount;  // Trường discount

    // Getter và Setter cho trường discount
    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    // Getter và Setter cho các trường còn lại
    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Double getSum() {
        return sum;
    }

    public void setSum(Double sum) {
        this.sum = sum;
    }
}





