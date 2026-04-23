package com.hotel.hotelreservationdemo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Regular")
public class RegularCustomer extends Customer {

    public RegularCustomer() {
        super();
        this.setType("Regular");
    }

    public RegularCustomer(String name, String email, String phone) {
        super(name, email, phone, "Regular");
    }

    @Override
    public double calculateDiscount(double amount) {
        return 0; // No discount for regular customers
    }
}
