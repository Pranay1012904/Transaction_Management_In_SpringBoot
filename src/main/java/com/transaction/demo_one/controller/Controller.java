package com.transaction.demo_one.controller;

import com.transaction.demo_one.entity.Orders;
import com.transaction.demo_one.service.OrderProcessing.OrderProcessingService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory/mapping")
@AllArgsConstructor
public class Controller {

    private OrderProcessingService orderProcessingService;
    @PostMapping("/buy")
    public ResponseEntity<?> placeOrder(@RequestBody Orders order){
        return ResponseEntity.ok(orderProcessingService.placeOrder(order));
    }
}
