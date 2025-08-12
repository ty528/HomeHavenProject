package com.home.dto;


import java.util.Base64;

import com.home.enumm.Avability;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;

public class ProductDTO {

	private Long productId;
    private String category;
    private String description;
    private double price;
    private Avability availabe;
    private String imgeType;
	private String ProductName;
	private String imageData;
	private double rating;
	private double discount;

//	private int cartQty;
	

    // Constructors (optional)
    public ProductDTO() {}

   /* public ProductDTO(String category, String description, double price, Avability availabe) {
        this.category = category;
        this.description = description;
        this.price = price;
        this.availabe = availabe;
    }*/

    // Getters & Setters
    public String getCategory() {
        return category;
    }

    public ProductDTO(String category, String description, double price, Avability availabe, String imgeType,
			String productName, String imageData, double rating, double discount,byte [] image,Long productId ) {
		super();
		this.category = category;
		this.description = description;
		this.price = price;
		this.availabe = availabe;
		this.imgeType = imgeType;
		ProductName = productName;
		this.imageData = Base64.getEncoder().encodeToString(image);
		this.rating = rating;
		this.discount = discount;
		this.productId=productId;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Avability getAvailabe() {
        return availabe;
    }

    public void setAvailabe(Avability availabe) {
        this.availabe = availabe;
    }

    // toString() (Optional - for logging)
    @Override
    public String toString() {
        return "ProductDto{" +
                "category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", availabe=" + availabe +
                '}';
    }

	public String getImgeType() {
		return imgeType;
	}

	public void setImgeType(String imgeType) {
		this.imgeType = imgeType;
	}

	public String getProductName() {
		return ProductName;
	}

	public void setProductName(String productName) {
		ProductName = productName;
	}

	public String getImageData() {
		return imageData;
	}

	public void setImageData(String imageData) {
		this.imageData = imageData;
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
}
