package com.hotel.hotelreservationdemo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Cash")
public class CashPayment extends Payment {

    public CashPayment() {
        super();
        this.setMethod("Cash");
    }

    public CashPayment(Reservation reservation, double amount) {
        super(reservation, amount, "Cash");
    }

    @Override
    public void processPayment() {
        System.out.println("Processing cash payment of $" + getAmount() + " at the front desk.");
    }
}
