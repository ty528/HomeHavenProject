package com.home.dto;

import com.home.entity.Address;
import com.home.entity.Users;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class AddressDto 
{
	
	Long addressID;
	
	int houseno;
	

	String street;
	

	String landmark;
	
	
	String pincode;
	

	String state;
	
	Users user;
	
	String city;
	
	String mobileNo;
	
	
	public String getMobileNo() {
		return mobileNo;
	}


	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	
	public AddressDto()
	{
		
	}


	public AddressDto(Long addressID, int houseno, String street, String landmark, String pincode, String state,
			Users user, String city,String mobileNo) {
		super();
		this.addressID = addressID;
		this.houseno = houseno;
		this.street = street;
		this.landmark = landmark;
		this.pincode = pincode;
		this.state = state;
		this.user = user;
		this.city = city;
		this.mobileNo=mobileNo;
	}


	public Long getAddressID() {
		return addressID;
	}

	public void setAddressID(Long addressID) {
		this.addressID = addressID;
	}

	public int getHouseno() {
		return houseno;
	}

	public void setHouseno(int houseno) {
		this.houseno = houseno;
	}

	public String getStreet() {
		return street;
	}

	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public void setStreet(String street) {
		this.street = street;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Address dtoToAddress()
	{
		System.out.println("dekekddndklmsldcm");
		return new Address(addressID, houseno, street, landmark, pincode, state, user,city,mobileNo);
	}

	@Override
	public String toString() {
		return "AddressDto [addressID=" + addressID + ", houseno=" + houseno + ", street=" + street + ", landmark="
				+ landmark + ", pincode=" + pincode + ", state=" + state + ", user=" + user + "City" + city + "]";
	}
}
