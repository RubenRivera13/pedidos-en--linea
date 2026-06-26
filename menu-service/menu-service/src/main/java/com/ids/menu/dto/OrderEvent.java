package com.ids.menu.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
	
	private Long orderId;
	private Long menuItemId;
	private String nombreCliente;
	private Integer cantidad;
	private BigDecimal total;

}
