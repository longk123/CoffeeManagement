package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class DeletedTablenumber {

    @Id
    private Long tablenumber;

    // Getters and Setters
    public Long getTablenumber() {
        return tablenumber;
    }

    public void setTablenumber(Long tablenumber) {
        this.tablenumber = tablenumber;
    }
}
