package com.example.sproject.service;

import java.util.Date;
import java.util.List;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sproject.dao.CartItemRepository;
import com.example.sproject.dao.ShoppingCartRepository;
import com.example.sproject.model.CartItem;
import com.example.sproject.model.Product;
import com.example.sproject.model.ShoppingCart;



@Service
public class ShoppingCartService {

	@Autowired
	private ShoppingCartRepository shoppingCartRepository;
	@Autowired
	private ServiceImpl productService;
	@Autowired 
	CartItemRepository cartItemRepository;
	
	public ShoppingCart addShoppingCartFirstTime(int pid, String sessionToken, int quantity) {
		ShoppingCart shoppingCart = new ShoppingCart();
		CartItem cartItem = new CartItem();
		cartItem.setQuantity(quantity);
		cartItem.setDate(new Date());
		cartItem.setProduct(productService.getProductById(pid));
		shoppingCart.getItems().add(cartItem);
		shoppingCart.setSessionToken(sessionToken);
		shoppingCart.setDate(new Date());
		return shoppingCartRepository.save(shoppingCart);

	}

	public ShoppingCart addToExistingShoppingCart(int pid, String sessionToken, int quantity) {

		ShoppingCart shoppingCart = shoppingCartRepository.findBySessionToken(sessionToken);
		Product p = productService.getProductById(pid);
		Boolean productDoesExistInTheCart = false;
		if (shoppingCart != null) {
		   List<CartItem> items = shoppingCart.getItems();
			for (CartItem item : items) {
				if (item.getProduct().equals(p)) {
					productDoesExistInTheCart = true;
					item.setQuantity(item.getQuantity() + quantity);
					shoppingCart.setItems(items);
					return shoppingCartRepository.saveAndFlush(shoppingCart);  
				}
				
			}
		}
		if(!productDoesExistInTheCart && (shoppingCart != null))
		{
			CartItem cartItem1 = new CartItem();
			cartItem1.setDate(new Date());
			cartItem1.setQuantity(quantity);
			cartItem1.setProduct(p);
			shoppingCart.getItems().add(cartItem1);
			return shoppingCartRepository.saveAndFlush(shoppingCart);
		}
		
		
		return this.addShoppingCartFirstTime(pid, sessionToken, quantity);

	}

	public ShoppingCart getShoppingCartBySessionTokent(String sessionToken) {
		
		return  shoppingCartRepository.findBySessionToken(sessionToken);
	}

	public CartItem updateShoppingCartItem(int pid, int quantity) {
		CartItem cartItem = cartItemRepository.findById(pid).get();
		cartItem.setQuantity(quantity);
		return cartItemRepository.saveAndFlush(cartItem);
		
	}

	public ShoppingCart removeCartIemFromShoppingCart(int pid, String sessionToken) {
		ShoppingCart shoppingCart = shoppingCartRepository.findBySessionToken(sessionToken);
		List<CartItem> items = shoppingCart.getItems();
		CartItem cartItem = null;
		for(CartItem item : items) {
			if(item.getPid()==pid) {
				cartItem = item;
			}
		}
		items.remove(cartItem);
		cartItemRepository.delete(cartItem);
	    shoppingCart.setItems(items);
	    return shoppingCartRepository.save(shoppingCart);
	}

	public void clearShoppingCart(String sessionToken) {
		ShoppingCart sh = shoppingCartRepository.findBySessionToken(sessionToken);
		shoppingCartRepository.delete(sh);
		
	}
    
	
	public List<CartItem> allcart()
	{
		
		return (List<CartItem>)cartItemRepository.findAll();
	}
	public List<ShoppingCart> shopp()
	{
		return shoppingCartRepository.findAll();
	}
}
