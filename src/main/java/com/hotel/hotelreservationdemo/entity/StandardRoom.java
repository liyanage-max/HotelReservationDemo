package com.hotel.hotelreservationdemo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Standard")
public class StandardRoom extends Room {

    public StandardRoom() {
        super();
        this.setType("Standard");
    }

    public StandardRoom(double price, boolean availability) {
        super("Standard", price, availability);
    }

    @Override
    public String displayDetails() {
        return "Standard Room - Price: $" + getPrice() + ", Available: " + isAvailability();
    }
}
