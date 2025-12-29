package com.transaction.demo_one.service.impl;

import com.transaction.demo_one.entity.Orders;
import com.transaction.demo_one.repository.OrderRepository;
import com.transaction.demo_one.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

    private OrderRepository orderRepository;

    @Override
    public Orders saverOrder(Orders order) {
        return orderRepository.save(order);
    }
}
