package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.OrderService;

@Controller
@RequestMapping("/admin/orders")   // For ADMIN
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String listAllOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "admin/admin-orders";
    }

    @PostMapping("/update/{id}")
    public String updateOrderStatus(@PathVariable Long id, @RequestParam("status") String status) {
        orderService.updateOrderStatus(id, status);
        return "redirect:/admin/orders";
    }
}
