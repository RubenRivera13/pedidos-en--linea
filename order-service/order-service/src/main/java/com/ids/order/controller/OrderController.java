package com.ids.order.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ids.order.model.Order;
import com.ids.order.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
	private final OrderService service;
	
	public OrderController(OrderService service) {
		this.service = service;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Order crear(@Valid @RequestBody Order order) {
		return service.crear(order);
	}
	
	@GetMapping
	public List<Order> listar(){
		return service.listarTodos();
	}
	
	@GetMapping("/{id}")
	public Order buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

}
