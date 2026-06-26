package com.ids.menu.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.ids.menu.dto.OrderEvent;

@Component
public class OrderConsumer {

	@KafkaListener(
			topics = "restaurant-events",
			groupId = "menu-group"
		)
	public void comsumir(OrderEvent event) {
		
		System.out.println();
		System.out.println("=========================================================");
		System.out.println("Pedido recibido desde Kafka");
		System.out.println("Pedido: " + event.getOrderId());
		System.out.println("Cliente: " + event.getNombreCliente());
		System.out.println("Platillo " + event.getMenuItemId());
		System.out.println("Cantidad: " + event.getCantidad());
		System.out.println("Total: $" + event.getTotal());
		System.out.println("==========================================================");
		System.out.println();
		
	}
	
}
