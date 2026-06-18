package com.vitg.dto;

import lombok.Data;

@Data
public class ClientAddressDTO {
	
	private int id;
	
    private String country;
	
	private String state;
	
	private String city;
	
	private int pincode;
	
	private String addressLine;

}
