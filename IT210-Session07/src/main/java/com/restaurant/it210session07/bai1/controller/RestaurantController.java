package com.restaurant.it210session07.bai1.controller;

import com.restaurant.it210session07.bai1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/merchant")
public class RestaurantController {

    @GetMapping("/profile")
    public String showForm(Model model) {
        model.addAttribute("restaurantProfile", new RestaurantProfile());
        return "bai1/profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute("restaurantProfile") RestaurantProfile profile) {

        System.out.println("Tên quán: " + profile.getName());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());

        return "bai1/success";
    }
}
