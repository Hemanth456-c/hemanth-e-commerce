package com.ecommerce.controller;

import com.ecommerce.model.OrderRequest;
import com.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class CheckoutController {

    private final OrderService orderService;

    public CheckoutController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/checkout")
    public String checkoutPage(Model model) {
        model.addAttribute("pageTitle", "Checkout");
        return "checkout";
    }

    @GetMapping("/order-success")
    public String orderSuccess(Model model) {
        model.addAttribute("pageTitle", "Order Confirmed");
        return "order-success";
    }

    @PostMapping("/api/orders")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> placeOrder(
            @Valid @RequestBody OrderRequest request,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            Map<String, Object> body = new HashMap<>();
            body.put("success", false);
            body.put("message", bindingResult.getAllErrors().get(0).getDefaultMessage());
            return ResponseEntity.badRequest().body(body);
        }

        long orderId = orderService.placeOrder(request);
        Map<String, Object> body = new HashMap<>();
        body.put("success", true);
        body.put("orderId", orderId);
        body.put("message", "Order placed successfully!");
        return ResponseEntity.ok(body);
    }
}
