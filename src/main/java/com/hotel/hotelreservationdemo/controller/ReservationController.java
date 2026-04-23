package com.hotel.hotelreservationdemo.controller;

import com.hotel.hotelreservationdemo.entity.Reservation;
import com.hotel.hotelreservationdemo.repository.ReservationRepository;
import com.hotel.hotelreservationdemo.repository.RoomRepository;
import com.hotel.hotelreservationdemo.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservation")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private RoomRepository roomRepository;

    @GetMapping("/book")
    public String showBookingForm(Model model) {
        model.addAttribute("rooms", roomRepository.findByAvailabilityTrue());
        return "reservation/book";
    }

    @PostMapping("/book")
    public String processBooking(@RequestParam("customerId") Long customerId,
                                 @RequestParam("roomId") Long roomId,
                                 @RequestParam("checkInDate") String checkInDate,
                                 @RequestParam("checkOutDate") String checkOutDate) {
        Reservation reservation = reservationService.bookRoom(customerId, roomId, checkInDate, checkOutDate);
        return "redirect:/payment/process?reservationId=" + reservation.getReservationId();
    }

    @GetMapping("/search")
    public String searchReservations(@RequestParam(value = "customerId", required = false) Long customerId, Model model) {
        if (customerId != null) {
            model.addAttribute("reservations", reservationRepository.findByCustomer_CustomerId(customerId));
        }
        return "reservation/search";
    }
}
