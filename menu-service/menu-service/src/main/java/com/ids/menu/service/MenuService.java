package com.ids.menu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ids.menu.exception.ResourceNotFoundException;
import com.ids.menu.model.MenuItem;
import com.ids.menu.repository.MenuRepository;

@Service
public class MenuService {
	
	private final MenuRepository repository;
	
	public MenuService(MenuRepository repository) {
		this.repository = repository;
	}
	
	//Crear
	public MenuItem guardar(MenuItem menuItem) {
		return repository.save(menuItem);
	}
	
	//Listar todos
	public List<MenuItem> listarTodos(){
		return repository.findAll();
	}
	
	//Listar disponibles
	public List<MenuItem> listarDisponibles(){
		return repository.findByDisponibleTrue();
	}
	
	//Buscar por ID
	public MenuItem buscarPorId(Long id) {
		return repository.findById(id)
					.orElseThrow(() -> 
					new ResourceNotFoundException("No existe un platillo con id " + id));
	}
	
	//Actualizar
	public MenuItem actualizar(Long id, MenuItem nuevoMenu) {
		
		MenuItem existente = buscarPorId(id);
		
		existente.setNombre(nuevoMenu.getNombre());
		existente.setDescripcion(nuevoMenu.getDescripcion());
		existente.setPrecio(nuevoMenu.getPrecio());
		existente.setCategoria(nuevoMenu.getCategoria());
		existente.setDisponible(nuevoMenu.getDisponible());
		
		return repository.save(existente);
		
	}

}
