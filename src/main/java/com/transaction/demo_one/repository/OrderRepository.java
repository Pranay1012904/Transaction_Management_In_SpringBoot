package com.transaction.demo_one.repository;

import com.transaction.demo_one.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Orders,Integer> {
}
