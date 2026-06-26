package com.ids.order.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.ids.order.dto.MenuItemDTO;

@Component
public class MenuClient {
	
	private final RestClient restClient;
	
	public MenuClient(RestClient restClient) {
		this.restClient = restClient;
	}
	
	public MenuItemDTO obtenerMenu(Long id) {
		
		return restClient.get()
				  .uri("api/menu/{id}", id)
				  .retrieve()
				  .body(MenuItemDTO.class);
		
	}
	
}
