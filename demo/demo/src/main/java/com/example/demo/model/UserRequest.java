package com.example.demo.model;

public class UserRequest {

    private String userid;  // ID người dùng
    private float discount;  // Chiết khấu, kiểu float

    // Getter và Setter cho các trường
    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }
}
