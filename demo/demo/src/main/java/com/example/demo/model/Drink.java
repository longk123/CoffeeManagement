package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "drinks")
public class Drink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Tự động sinh giá trị cho drinkID
    @Column(name = "drinkID")
    private int drinkID;

    @Column(name = "drinkname")
    private String drinkname;

    @Column(name = "price")
    private double price;

    @Column(name = "img")
    private String img;

    // Constructors
    public Drink() {
    }

    public Drink(String drinkname, double price, String img) {
        this.drinkname = drinkname;
        this.price = price;
        this.img = img;
    }

    // Getters and Setters
    public int getDrinkID() {
        return drinkID;
    }

    public void setDrinkID(int drinkID) {
        this.drinkID = drinkID;
    }

    public String getDrinkname() {
        return drinkname;
    }

    public void setDrinkname(String drinkname) {
        this.drinkname = drinkname;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
