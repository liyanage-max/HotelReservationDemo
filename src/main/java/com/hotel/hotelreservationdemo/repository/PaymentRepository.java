package com.hotel.hotelreservationdemo.repository;

import com.hotel.hotelreservationdemo.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
