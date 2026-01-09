package com.example.sproject.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sproject.model.ShoppingCart;

public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Integer> {
	ShoppingCart findBySessionToken(String sessionToken);

}
