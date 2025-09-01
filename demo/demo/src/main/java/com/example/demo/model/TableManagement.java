package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tablemanagement")
public class TableManagement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Hibernate tự động sinh giá trị cho ID
    private Long id;

    private String state;
    private String tablenumber;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getTablenumber() {
        return tablenumber;
    }

    public void setTablenumber(String tablenumber) {
        this.tablenumber = tablenumber;
    }
}
