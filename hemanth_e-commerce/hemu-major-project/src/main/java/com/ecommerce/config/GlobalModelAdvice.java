package com.ecommerce.config;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAdvice {

    @ModelAttribute("userName")
    public String userName(HttpSession session) {
        Object name = session.getAttribute("userName");
        return name != null ? name.toString() : null;
    }

    @ModelAttribute("userEmail")
    public String userEmail(HttpSession session) {
        Object email = session.getAttribute("userEmail");
        return email != null ? email.toString() : null;
    }
}
