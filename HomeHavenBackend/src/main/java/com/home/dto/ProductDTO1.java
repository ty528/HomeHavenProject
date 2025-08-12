package com.home.dto;

import java.io.Serializable;
import java.util.List;

import com.home.entity.Product;
import com.home.enumm.Avability;

public class ProductDTO1 
{
	String category;
	Avability avability;
	String imageType;
	String imageData;
	double rent;
	double rating;
	double discount;
	String descr;
	
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Avability getAvability() {
		return avability;
	}

	public void setAvability(Avability avability) {
		this.avability = avability;
	}

	public String getImageType() {
		return imageType;
	}

	public void setImageType(String imageType) {
		this.imageType = imageType;
	}

	public String getImageData() {
		return imageData;
	}

	public void setImageData(String imageData) {
		this.imageData = imageData;
	}

	public double getRent() {
		return rent;
	}

	public void setRent(double rent) {
		this.rent = rent;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public double getDiscount() {
		return discount;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public int getCatQty() {
		return catQty;
	}

	public void setCatQty(int catQty) {
		this.catQty = catQty;
	}

	int catQty;
	
	public ProductDTO1()
	{
		
	}
	
	public ProductDTO1(String category, String descr, double rent, Avability avability, String imageType, String productName, String imageData,
			double rating, double discount, byte[] bs, int cartQty)
	{
		this.category=category;
		this.avability=avability;
		this.imageType=imageType;
		this.imageData=imageData;
		this.rent=rent;
		this.rating=rating;
		this.discount=discount;
		this.descr=descr;
		this.catQty=cartQty;
	}
}
