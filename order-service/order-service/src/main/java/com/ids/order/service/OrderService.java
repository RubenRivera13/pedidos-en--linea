package com.ids.order.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ids.order.client.MenuClient;
import com.ids.order.dto.MenuItemDTO;
import com.ids.order.dto.OrderEvent;
import com.ids.order.exception.ResourceNotFoundException;
import com.ids.order.kafka.OrderProducer;
import com.ids.order.model.Order;
import com.ids.order.repository.OrderRepository;

@Service
public class OrderService {

	private final OrderRepository repository;
	private final MenuClient menuClient;
	private final OrderProducer producer;
	
	public OrderService(OrderRepository repository, MenuClient menuClient, OrderProducer producer) {
		this.repository = repository;
		this.menuClient = menuClient;
		this.producer = producer;
	}
	
	public Order crear(Order order) {

	    MenuItemDTO menu = menuClient.obtenerMenu(order.getMenuItemId());

	    if (menu == null) {
	        throw new ResourceNotFoundException("El platillo no existe");
	    }

	    if (!Boolean.TRUE.equals(menu.getDisponible())) {
	        throw new IllegalArgumentException("El platillo no esta disponible");
	    }

	    BigDecimal total = menu.getPrecio()
	            .multiply(BigDecimal.valueOf(order.getCantidad()));

	    order.setTotal(total);

	    Order pedidoGuardado = repository.save(order);
	    
	    OrderEvent event = new OrderEvent(
	    		pedidoGuardado.getId(),
	    		pedidoGuardado.getMenuItemId(),
	    		pedidoGuardado.getNombreCliente(),
	    		pedidoGuardado.getCantidad(),
	    		pedidoGuardado.getTotal()
	    		);
	    
	    producer.enviar(event);
	    
	    return pedidoGuardado;
	}
	
	public List<Order> listarTodos() {
		return repository.findAll();
	}
	
	public Order buscarPorId(Long id) {
		
		return repository.findById(id)
				    .orElseThrow(() ->
				          new ResourceNotFoundException(
				        		  "Pedido no encontrado"));
		
	}
	
}
