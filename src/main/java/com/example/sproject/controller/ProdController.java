package com.example.sproject.controller;





import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.sproject.model.Product;
import com.example.sproject.service.service;


@Controller

public class ProdController {
	
	@Autowired
	private service serv;
	

	@GetMapping("/home")
	public String home()

	{
		
		return "home";
	}
	
	
	
	
	
	
	
	@PostMapping("/saveprod")
	public String save(@ModelAttribute  Product prod)
	{
		System.out.println(prod);
         serv.save(prod);
         
         return "redirect:home";
	}
	
	
	
	
	@GetMapping("/vprod")
	public String view(Model mod)
	{
	   mod.addAttribute("products", serv.view());
	   
		
		return "vprod";
	}
	
	
	
	@GetMapping("/addprod")
	public String Addproduct()
	{
		
		
		return "addprod";
	}
	
	@GetMapping("/contact")
	public String contact()

	{
		
		return "contact";
	}
	
	@GetMapping("/gallary")
	public String gallary()

	{
		
		return "gallary";
	}
	

}
