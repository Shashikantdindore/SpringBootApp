package com.example.sproject.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sproject.model.*;

@Repository
public interface ProdRepository extends JpaRepository<Product, Integer> {

}
