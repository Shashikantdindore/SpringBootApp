package com.example.sproject.service;

import java.util.List;



import com.example.sproject.model.Product;

public interface service {
	
	 Product save(Product prod);
	 List<Product> view();
	 int addcart(int pid);
	 Product getProductById(int pid);

	
	
}
