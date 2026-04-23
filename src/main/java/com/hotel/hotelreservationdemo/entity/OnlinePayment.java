package com.hotel.hotelreservationdemo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Online")
public class OnlinePayment extends Payment {

    public OnlinePayment() {
        super();
        this.setMethod("Online");
    }

    public OnlinePayment(Reservation reservation, double amount) {
        super(reservation, amount, "Online");
    }

    @Override
    public void processPayment() {
        System.out.println("Processing online payment of $" + getAmount());
    }
}
