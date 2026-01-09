package com.example.sproject.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.sproject.model.CartItem;
import com.example.sproject.service.ShoppingCartService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class CartController {

	@Autowired
	private ShoppingCartService shoppingCartService;

	@PostMapping("/addToCart")
	public String addToCart(HttpServletRequest request, Model model, @RequestParam("pid") int pid,
			@RequestParam("quantity") int quantity) {

		// sessiontToken
		String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
		if (sessionToken == null) {

			sessionToken = UUID.randomUUID().toString();
			request.getSession().setAttribute("sessiontToken", sessionToken);
			shoppingCartService.addShoppingCartFirstTime(pid, sessionToken, quantity);
		} else {
			shoppingCartService.addToExistingShoppingCart(pid, sessionToken, quantity);
		}
		return "redirect:/shoppingCart";
	}

	@GetMapping("/shoppingCart")
	public String showShoopingCartView(HttpServletRequest request, Model model) {
		
		model.addAttribute("cartitem", shoppingCartService.allcart());
		model.addAttribute("shopitem", shoppingCartService.shopp());
	    
        
		return "shoppingCart";
	}

	@PostMapping("/updateShoppingCart")
	public String updateCartItem(@RequestParam("item_id") int pid, @RequestParam("quantity") int quantity) {

		shoppingCartService.updateShoppingCartItem(pid, quantity);
		return "redirect:shoppingCart";
	}

	@GetMapping("/removeCartItem/{pid}")
	public String removeItem(@PathVariable("pid") int pid, HttpServletRequest request) {
		String sessionToken = (String) request.getSession(false).getAttribute("sessiontToken");
		System.out.println("got here ");
		shoppingCartService.removeCartIemFromShoppingCart(pid, sessionToken);
		return "redirect:/shoppingCart";
	}

	@GetMapping("/clearShoppingCart")
	public String clearShoopiString(HttpServletRequest request) {
		String sessionToken = (String) request.getSession(false).getAttribute("sessiontToken");
		request.getSession(false).removeAttribute("sessiontToken");
		shoppingCartService.clearShoppingCart(sessionToken);
		return "redirect:/shoppingCart";
	}
}
