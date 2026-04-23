package com.session14.ex03.controller;

import com.session14.ex03.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/cancel")
    public String showCancelPage() {
        return "cancel";
    }

    @PostMapping("/cancel")
    public String cancelOrder(@RequestParam(required = false) Long orderId, Model model) {
        model.addAttribute("orderId", orderId);

        if (orderId == null) {
            model.addAttribute("message", "Vui lòng nhập Order ID");
            return "cancel";
        }

        try {
            orderService.cancelOrder(orderId);
            model.addAttribute("message", "Huỷ đơn thành công!");
        } catch (Exception e) {
            model.addAttribute("message", "Huỷ đơn thất bại: " + e.getMessage());
        }

        return "cancel";
    }
    @GetMapping("/cancel-test")
    @ResponseBody
    public String cancelTest(@RequestParam Long orderId) {
        orderService.cancelOrder(orderId);
        return "Huỷ thành công (test)";
    }
}