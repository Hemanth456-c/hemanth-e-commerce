package com.ecommerce.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private static final String DEMO_EMAIL = "demo@shop.com";
    private static final String DEMO_PASSWORD = "demo123";

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("userEmail") != null) {
            return "redirect:/products";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (DEMO_EMAIL.equalsIgnoreCase(email.trim()) && DEMO_PASSWORD.equals(password)) {
            session.setAttribute("userEmail", email.trim());
            session.setAttribute("userName", "Demo User");
            return "redirect:/products";
        }
        redirectAttributes.addFlashAttribute("error", "Invalid credentials. Use demo@shop.com / demo123");
        return "redirect:/login";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("pageTitle", "Sign Up");
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (name.isBlank() || email.isBlank() || password.length() < 6) {
            redirectAttributes.addFlashAttribute("error", "Fill all fields. Password must be at least 6 characters.");
            return "redirect:/signup";
        }
        session.setAttribute("userEmail", email.trim());
        session.setAttribute("userName", name.trim());
        redirectAttributes.addFlashAttribute("success", "Account created (mock). You are now signed in.");
        return "redirect:/products";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/products";
    }
}
