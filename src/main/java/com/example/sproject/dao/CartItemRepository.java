package com.example.sproject.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sproject.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {

}
