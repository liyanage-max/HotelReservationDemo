package com.hotel.hotelreservationdemo.controller;

import com.hotel.hotelreservationdemo.entity.CashPayment;
import com.hotel.hotelreservationdemo.entity.OnlinePayment;
import com.hotel.hotelreservationdemo.entity.Payment;
import com.hotel.hotelreservationdemo.entity.Reservation;
import com.hotel.hotelreservationdemo.repository.PaymentRepository;
import com.hotel.hotelreservationdemo.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @GetMapping("/process")
    public String showPaymentForm(@RequestParam("reservationId") Long reservationId, Model model) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid reservation Id:" + reservationId));
        model.addAttribute("reservation", reservation);
        return "payment/process";
    }

    @PostMapping("/process")
    public String processPayment(@RequestParam("reservationId") Long reservationId,
                                 @RequestParam("paymentMethod") String paymentMethod) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid reservation Id:" + reservationId));

        Payment payment;
        if ("Online".equalsIgnoreCase(paymentMethod)) {
            payment = new OnlinePayment(reservation, reservation.getTotalAmount());
        } else {
            payment = new CashPayment(reservation, reservation.getTotalAmount());
        }
        
        payment.processPayment();
        paymentRepository.save(payment);

        return "redirect:/payment/history";
    }

    @GetMapping("/history")
    public String paymentHistory(Model model) {
        model.addAttribute("payments", paymentRepository.findAll());
        return "payment/history";
    }
}
