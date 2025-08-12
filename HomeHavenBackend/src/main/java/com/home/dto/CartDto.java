package com.home.dto;

import java.util.List;

import com.home.entity.Cart;
import com.home.entity.Product;
import com.home.entity.Users;

public class CartDto
{
	Long productId;
	
	int qty;
	
	Users user;
	
	Product product;

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	

	public Long getProductId() {
		return productId;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	
	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public Cart toCart(Product p) 
	{
		this.product=p;
		return new Cart(this.qty,List.of(this.product),this.user);
	}
	
}
