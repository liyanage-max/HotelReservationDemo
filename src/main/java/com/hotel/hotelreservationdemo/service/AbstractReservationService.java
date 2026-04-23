package com.hotel.hotelreservationdemo.service;

import com.hotel.hotelreservationdemo.entity.Reservation;

public abstract class AbstractReservationService {

    // Abstraction showing logic checking
    public abstract boolean checkAvailability(Long roomId);

    public abstract Reservation bookRoom(Long customerId, Long roomId, String checkIn, String checkOut);
}
