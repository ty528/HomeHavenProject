package com.home.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class
, property ="orderId"
)
public class Orders 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long orderId;
	
	@ManyToOne
	Users user;
	
	@OneToOne
	Address add;
	
	@ManyToOne
	@JoinColumn
	Product product;
	
	String orderStatus;
	
	LocalDate orderDate;
	
	int orderQty;
	
	public Orders()
	{
		
	}

	public Orders( Users user, Address add, Product product, String orderStatus, LocalDate orderDate,int orderQty) {
		super();
		//this.orderId = orderId;
		this.user = user;
		this.add = add;
		this.product = product;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
		this.orderQty=orderQty;
	}

	public int getOrderQty() {
		return orderQty;
	}

	public void setOrderQty(int orderQty) {
		this.orderQty = orderQty;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public LocalDate getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Address getAdd() {
		return add;
	}

	public void setAdd(Address add) {
		this.add = add;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}
	
}
