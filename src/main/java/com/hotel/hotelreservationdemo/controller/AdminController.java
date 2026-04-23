package com.hotel.hotelreservationdemo.controller;

import com.hotel.hotelreservationdemo.entity.Admin;
import com.hotel.hotelreservationdemo.repository.AdminRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @GetMapping("/login")
    public String showLoginForm() {
        return "admin/login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               HttpSession session,
                               Model model) {
        
        // Ensure admin user exists for testing purposes
        if (adminRepository.count() == 0) {
            adminRepository.save(new Admin("admin", "admin123"));
        }

        Optional<Admin> adminOptional = adminRepository.findByUsernameAndPassword(username, password);
        
        if (adminOptional.isPresent()) {
            session.setAttribute("admin", adminOptional.get());
            return "redirect:/admin/rooms"; // Dashboard with room list
        } else {
            model.addAttribute("error", "Invalid Credentials");
            return "admin/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("admin");
        return "redirect:/admin/login";
    }
}
