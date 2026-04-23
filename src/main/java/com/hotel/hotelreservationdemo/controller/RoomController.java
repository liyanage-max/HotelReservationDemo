package com.hotel.hotelreservationdemo.controller;

import com.hotel.hotelreservationdemo.entity.DeluxeRoom;
import com.hotel.hotelreservationdemo.entity.Room;
import com.hotel.hotelreservationdemo.entity.StandardRoom;
import com.hotel.hotelreservationdemo.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/rooms")
public class RoomController {

    @Autowired
    private RoomRepository roomRepository;

    @GetMapping
    public String listRooms(Model model) {
        model.addAttribute("rooms", roomRepository.findAll());
        return "admin/dashboard"; // Assuming admin dashboard shows rooms
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        return "room/add";
    }

    @PostMapping("/add")
    public String addRoom(@RequestParam("roomCategory") String roomCategory,
                          @RequestParam("price") double price,
                          @RequestParam(value = "availability", defaultValue = "false") boolean availability) {
        Room room;
        if ("Deluxe".equalsIgnoreCase(roomCategory)) {
            room = new DeluxeRoom(price, availability);
        } else {
            room = new StandardRoom(price, availability);
        }
        roomRepository.save(room);
        return "redirect:/admin/rooms";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") long id, Model model) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid room Id:" + id));
        model.addAttribute("room", room);
        return "room/update";
    }

    @PostMapping("/update/{id}")
    public String updateRoom(@PathVariable("id") long id, 
                             @RequestParam("price") double price,
                             @RequestParam(value = "availability", defaultValue = "false") boolean availability) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid room Id:" + id));
        room.setPrice(price);
        room.setAvailability(availability);
        roomRepository.save(room);
        return "redirect:/admin/rooms";
    }

    @GetMapping("/delete/{id}")
    public String deleteRoom(@PathVariable("id") long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid room Id:" + id));
        roomRepository.delete(room);
        return "redirect:/admin/rooms";
    }
}
