package com.ids.menu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ids.menu.model.MenuItem;

public interface MenuRepository extends JpaRepository<MenuItem, Long>{
	List<MenuItem> findByDisponibleTrue();
}
