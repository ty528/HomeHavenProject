package com.home.dto;

public class AddressDto1 
{
	Long addressID;
	
	public Long getAddressID() {
		return addressID;
	}


	public void setAddressID(Long addressID) {
		this.addressID = addressID;
	}


	int houseno;
	

	String street;
	

	String landmark;
	
	
	String pincode;
	

	String state;

	String city;
	
	String mobileNumber;
	

	public String getMobileNumber() {
		return mobileNumber;
	}


	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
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


	public AddressDto1(Long addressID, int houseno, String street, String landmark, String pincode, String state,String city,
			String mobileNo) {
		super();
		this.addressID = addressID;
		this.houseno = houseno;
		this.street = street;
		this.landmark = landmark;
		this.pincode = pincode;
		this.state = state;
		this.city=city;
		this.mobileNumber=mobileNo;
	}

}
