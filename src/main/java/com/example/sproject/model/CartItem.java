package com.example.sproject.model;

import java.util.Date;
import java.util.Objects;

import jakarta.persistence.*;


@Entity
@Table(name = "cartitem")
public class CartItem {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int pid;
	private int quantity;
	@Temporal(TemporalType.DATE)
	private Date date;
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "prodid",nullable=false, updatable=false)
	private Product product;

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	

	@Override
	public int hashCode() {
		return Objects.hash(date, pid, product, quantity);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CartItem other = (CartItem) obj;
		return Objects.equals(date, other.date) && pid == other.pid && Objects.equals(product, other.product)
				&& quantity == other.quantity;
	}

	@Override
	public String toString() {
		return "CartItem [id=" + pid + ", product=" + product + "]";
	}

}
