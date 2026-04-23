package com.hotel.hotelreservationdemo.controller;

import com.hotel.hotelreservationdemo.entity.Customer;
import com.hotel.hotelreservationdemo.entity.RegularCustomer;
import com.hotel.hotelreservationdemo.entity.VIPCustomer;
import com.hotel.hotelreservationdemo.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "customer/register";
    }

    @PostMapping("/register")
    public String registerCustomer(@RequestParam("name") String name,
                                   @RequestParam("email") String email,
                                   @RequestParam("phone") String phone,
                                   @RequestParam("customerType") String customerType) {
        Customer customer;
        if ("VIP".equalsIgnoreCase(customerType)) {
            customer = new VIPCustomer(name, email, phone);
        } else {
            customer = new RegularCustomer(name, email, phone);
        }
        customerRepository.save(customer);
        return "redirect:/";
    }

    @GetMapping("/profile/{id}")
    public String showProfile(@PathVariable("id") long id, Model model) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer Id:" + id));
        model.addAttribute("customer", customer);
        return "customer/profile";
    }

    @PostMapping("/profile/update/{id}")
    public String updateProfile(@PathVariable("id") long id,
                                @RequestParam("name") String name,
                                @RequestParam("phone") String phone) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer Id:" + id));
        customer.setName(name);
        customer.setPhone(phone);
        customerRepository.save(customer);
        return "redirect:/customer/profile/" + id;
    }
}
