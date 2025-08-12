package com.home.entity;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.home.dto.ProductDTO;
import com.home.enumm.Avability;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class
, property ="productId"
)
public class Product 
{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long productId;
	
	@Column(nullable = false)
	String productName;
	
	
	String descr;
	
	@Column(nullable = false)
	double rent;
	
	@Lob
	@Column(name = "image", columnDefinition = "LONGBLOB")
	byte[] image;
	
	@Column(nullable = false)
	int qty;
	
	//@Column(nullable = false)
	String category;
	
	double discount;
	
	String imgeType;
	
	String imageData;
	
	@Column(nullable = true)
	double rating;
	
	@ManyToMany(mappedBy = "products")
	@JsonIgnore
	List< Cart > cart;
	
	
	@OneToMany(mappedBy = "product",cascade = CascadeType.ALL)
	@JsonIgnore
	List< Orders > order;
	
	
	public List<Orders> getOrder() {
		return order;
	}
	public void setOrder(List<Orders> order) {
		this.order = order;
	}
	public List<Cart> getCart() {
		return cart;
	}
	public void setCart(List<Cart> cart) {
		this.cart = cart;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public String getImageData() {
		return imageData;
	}
	public void setImageData(String imageData) {
		this.imageData = imageData;
	}
	public String getImgeType() {
		return imgeType;
	}
	public void setImgeType(String imgeType) {
		this.imgeType = imgeType;
	}

	@Enumerated(EnumType.STRING)
	Avability available;

	
	 public Product() {
		 System.out.println("Hello Product");
	 } 
	public Avability getAvailable() {
		return available;
	}

	public void setAvailable(Avability available) {
		this.available = available;
	}

	public Long getProductId() {
		return productId;
	}

	public String getDescr() {
		return descr;
	}
	public void setDescr(String descr) {
		this.descr = descr;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}




	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", descr=" + descr + ", rent="
				+ rent + ", image=" + Arrays.toString(image) + ", qty=" + qty + ", category=" + category + ", discount="
				+ discount + ", available=" + available + "]";
	}
	public double getRent() {
		return rent;
	}

	public void setRent(double rent) {
		this.rent = rent;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		System.out.println("LOLLLLLLLLASS");
		this.image = image;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getDiscount() {
		return discount;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}
	
	public ProductDTO toProductDto()
	{
		System.out.println(this.rent);
		return new ProductDTO(this.category, this.descr, this.rent, this.available, this.imgeType,
				this.productName, this.imageData, this.rating, this.discount,this.image,this.productId);
	}
	
	public Product(int qty,Avability avability)
	{
		this.qty=qty;
		this.available=avability;
	}
	
}
