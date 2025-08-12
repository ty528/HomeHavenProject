package com.home.entity;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.home.dto.ProductDTO;
import com.home.dto.ProductDTO1;
import com.home.enumm.Avability;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class
, property ="cartID"
)
public class Cart 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long cartID;
	
	@Column(nullable = false)
	int qty;
	
	@ManyToMany()
	//@JsonIgnore
	List< Product> products;
	
	public Cart(int qty, List<Product> products, Users user) {
		super();
		//this.cartID = cartID;
		this.qty = qty;
		this.products = products;
		this.user = user;
	}
	
	public Cart()
	{
		
	}
	@ManyToOne
	@JoinColumn(unique = false)
	Users user;

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Long getCartID() {
		return cartID;
	}

	public void setCartID(Long cartID) {
		this.cartID = cartID;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}
	
	
	public List<ProductDTO1 >toProductDTO1(List<Product> products,int cartQty)
	{
		List< ProductDTO1 > productDto1=new ArrayList<>();
		for(Product p : products)
		{
			p.setImageData(Base64.getEncoder().encodeToString(p.getImage()));
			 productDto1.add(new ProductDTO1(p.getCategory(), p.descr, p.getRent(), p.getAvailable(), p.getImgeType(),
				p.getProductName(), p.getImageData(), p.getRating(), p.getDiscount(),p.getImage(),cartQty));
		}
		return productDto1;
	}
	
}
