package com.hotel.hotelreservationdemo.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Admin")
public class Admin extends User {

    public Admin() {
        super();
    }

    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void performRoleDuties() {
        System.out.println("Admin has full access to the system.");
    }
}
