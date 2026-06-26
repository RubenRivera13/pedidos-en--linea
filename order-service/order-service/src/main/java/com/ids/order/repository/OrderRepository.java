package com.ids.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ids.order.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

}
