package com.ids.order.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.ids.order.dto.OrderEvent;

@Component
public class OrderProducer {

	private static final String TOPIC = "restaurant-events";
	
	private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
	
	public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	public void enviar(OrderEvent event) {
		
		kafkaTemplate.send(TOPIC, event);
		
		System.out.println("Evento enviado a Kafka: " + event);
		
	}
	
}
