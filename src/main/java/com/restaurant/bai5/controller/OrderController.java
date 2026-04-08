package com.restaurant.bai5.controller;

import com.restaurant.bai5.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Controller
@RequestMapping("/bai5")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders/{id}")
    @ResponseBody
    public String viewOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }

    @PostMapping("/orders")
    @ResponseBody
    public String createOrder(@RequestParam String info) {
        return orderService.createOrder(info);
    }

    @DeleteMapping("/orders/{id}")
    @ResponseBody
    public String deleteOrder(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseBody
    public String handleTypeMismatch() {
        return "Loi: ID don hang phai la mot so !";
    }
}