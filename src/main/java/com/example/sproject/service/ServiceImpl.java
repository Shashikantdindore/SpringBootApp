package com.example.sproject.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.sproject.dao.ProdRepository;


import com.example.sproject.model.Product;


@Service
public class ServiceImpl implements service {
	
	@Autowired
	private ProdRepository prepo;
	
	
	
	
	
	
	
	

	public ServiceImpl(ProdRepository prepo) {
		super();
		this.prepo = prepo;
	}






	@Override
	public Product save(Product prod ) {
		
		
		prepo.save(prod);
		return prod;
	}






	@Override
	public List<Product> view() {
		// TODO Auto-generated method stub
		return (List<Product>)prepo.findAll();
	}






	@Override
	public int addcart(int pid) {
		
		
		
		
		
		return pid;
	}

	
	
	@Override
    public Product getProductById(int pid) {
		
		return prepo.findById(pid).get();
	}






	
	






	
	





	






	
}
