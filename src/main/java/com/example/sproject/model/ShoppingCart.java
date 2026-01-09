package com.example.sproject.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.persistence.Table;

@Entity
@Table(name = "shoppingcart")
public class ShoppingCart {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int pid;
	
	@Temporal(TemporalType.DATE)
	private Date date;
	
	@Transient
	private Double totalPrice;
	@Transient
	private int itemsNumber;
	
	@OneToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER )
	private List<CartItem> items = new ArrayList<CartItem>();
	
	private String sessionToken; 
	
	public ShoppingCart() {
	}

	public int getpid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Double getTotalPrice() {
		Double sum = 0.0;
		for(CartItem item : this.items) {
			sum = sum + item.getProduct().getPrice()*item.getQuantity();
		}
		return sum;
	}
	public int getItemsNumber() {
		return this.items.size();
	}

	public List<CartItem> getItems() {
		return items;
	}

	public void setItems(List<CartItem> items) {
		this.items = items;
	}

	public String getSessionToken() {
		return sessionToken;
	}

	public void setSessionToken(String sessionToken) {
		this.sessionToken = sessionToken;
	}

	@Override
	public int hashCode() {
		return Objects.hash(date, items, itemsNumber, pid, sessionToken, totalPrice);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ShoppingCart other = (ShoppingCart) obj;
		return Objects.equals(date, other.date) && Objects.equals(items, other.items)
				&& itemsNumber == other.itemsNumber && pid == other.pid
				&& Objects.equals(sessionToken, other.sessionToken) && Objects.equals(totalPrice, other.totalPrice);
	}
	
}