package com.home.entity;

import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.home.dto.AddressDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

	@Entity
	@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class
	, property ="addressID"
	)
public class Address 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long addressID;
	
	int houseno;
	
	@Column(nullable = false)
	String street;
	
	@Column(nullable =  false)
	String landmark;
	
	@Column(nullable = false)
	String pincode;
	
	@Column(nullable = false)
	String state;
	
	@Column(nullable = false)
	String city;
	
	@Column(nullable =  false)
	String mobileNo;
	
	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	@ManyToOne

	Users user;
	
	@OneToOne(mappedBy = "add")
	@JsonIgnore
	Orders order;

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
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
		//System.out.println(user);
		this.user = user;
	}
	
	public Address()
	{
		
	}


	public Address(Long addressID2, int houseno2, String street2, String landmark2, String pincode2, String state2,
			Users user2,String city,String mNo) {
		//System.out.println("aagya hoona bhai");
		this.addressID=addressID2;
		this.houseno=houseno2;
		this.landmark=landmark2;
		this.pincode=pincode2;
		this.state=state2;
		this.user=user2;
		this.street=street2;
		this.city=city;
		this.mobileNo=mNo;
	}

	@Override
	public String toString() {
		return "Address [addressID=" + addressID + ", houseno=" + houseno + ", street=" + street + ", landmark="
				+ landmark + ", pincode=" + pincode + ", state=" + state + ", user=" + user + "]";
	}

	public AddressDto toAddressDto() {
		System.out.println("Lol2.0");
		
		return new AddressDto(addressID, houseno, street, landmark, pincode, state, user,city,mobileNo) ;
	}
	
	
}
