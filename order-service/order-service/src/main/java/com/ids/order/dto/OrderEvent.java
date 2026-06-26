package com.ids.order.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
	
	private Long orderId;
	private Long MenuItemId;
	private String nombreCliente;
	private Integer cantidad;
	private BigDecimal total;
	
}
