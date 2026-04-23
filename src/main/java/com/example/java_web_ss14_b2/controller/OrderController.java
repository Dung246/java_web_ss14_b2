package com.example.java_web_ss14_b2.controller;

import com.example.java_web_ss14_b2.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/cancel")
    public String cancel(@RequestParam Long id) {
        try {
            orderService.cancelOrder(id);
            return " Hủy đơn thành công";
        } catch (Exception e) {
            return " Lỗi: " + e.getMessage();
        }
    }
}