package com.hotel.hotelreservationdemo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Deluxe")
public class DeluxeRoom extends Room {

    public DeluxeRoom() {
        super();
        this.setType("Deluxe");
    }

    public DeluxeRoom(double price, boolean availability) {
        super("Deluxe", price, availability);
    }

    @Override
    public String displayDetails() {
        return "Deluxe Room with Premium Amenities - Price: $" + getPrice() + ", Available: " + isAvailability();
    }
}
