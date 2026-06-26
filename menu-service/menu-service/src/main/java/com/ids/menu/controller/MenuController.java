package com.ids.menu.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.ids.menu.model.MenuItem;
import com.ids.menu.service.MenuService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/menu")
@Tag(name = "Menu", description = "API para administrar el menu del restaurante")
public class MenuController {
	
	private final MenuService service;
	
	public MenuController(MenuService service) {
		this.service = service;
	}
	
	@Operation(summary = "Registrar un nuevo platillo")
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public MenuItem crear(@Valid @RequestBody MenuItem menuItem) {
		return service.guardar(menuItem);
	}
	
	@Operation(summary = "Listar todos los platillos")
	@GetMapping
	public List<MenuItem> listarTodos(){
		return service.listarTodos();
	}
	
	@Operation(summary = "Listar platillos disponibles")
	@GetMapping("/available")
	public List<MenuItem> listarDisponibles(){
		return service.listarDisponibles();
	}
	
	@Operation(summary = "Buscar platillo por ID")
	@GetMapping("/{id}")
	public MenuItem obtenerPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@Operation(summary = "Actualizar un platillo")
	@PutMapping("/{id}")
	public MenuItem actualizar(@PathVariable Long id, @Valid @RequestBody MenuItem menuItem) {
		return service.actualizar(id, menuItem);
	}

}
