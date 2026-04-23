package com.hotel.hotelreservationdemo.service;

import com.hotel.hotelreservationdemo.entity.Customer;
import com.hotel.hotelreservationdemo.entity.Reservation;
import com.hotel.hotelreservationdemo.entity.Room;
import com.hotel.hotelreservationdemo.repository.CustomerRepository;
import com.hotel.hotelreservationdemo.repository.ReservationRepository;
import com.hotel.hotelreservationdemo.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class ReservationService extends AbstractReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public boolean checkAvailability(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid room Id:" + roomId));
        return room.isAvailability();
    }

    @Override
    @Transactional
    public Reservation bookRoom(Long customerId, Long roomId, String checkIn, String checkOut) {
        if (!checkAvailability(roomId)) {
            throw new IllegalStateException("Room is not available.");
        }

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer Id:" + customerId));
        Room room = roomRepository.findById(roomId).get();

        LocalDate checkInDate = LocalDate.parse(checkIn);
        LocalDate checkOutDate = LocalDate.parse(checkOut);
        long days = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        if (days <= 0) days = 1;

        double baseAmount = days * room.getPrice();
        double discount = customer.calculateDiscount(baseAmount); // Polymorphism
        double totalAmount = baseAmount - discount;

        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate, totalAmount);
        reservationRepository.save(reservation);

        // Update room availability
        room.setAvailability(false);
        roomRepository.save(room);

        return reservation;
    }
}
