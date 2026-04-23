package com.hotel.hotelreservationdemo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("VIP")
public class VIPCustomer extends Customer {

    public VIPCustomer() {
        super();
        this.setType("VIP");
    }

    public VIPCustomer(String name, String email, String phone) {
        super(name, email, phone, "VIP");
    }

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.15; // 15% discount for VIP
    }
}
