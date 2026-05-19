package com.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CartPageController {

    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("pageTitle", "Your Cart");
        return "cart";
    }
}
