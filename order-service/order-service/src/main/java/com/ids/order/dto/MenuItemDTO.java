package com.ids.order.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class MenuItemDTO {

	private Long id;
	
	private String nombre;
	
	private String description;
	
	private BigDecimal precio;
	
	private String categoria;
	
	private Boolean disponible;
	
}
