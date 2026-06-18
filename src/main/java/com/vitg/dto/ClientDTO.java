package com.vitg.dto;

import java.util.List;

import com.vitg.entity.Work;

import lombok.Data;

@Data
public class ClientDTO {
	
	
	private int id;
	
	private String name;
	
	private String phoneNumber;
	
	private String alternatePhoneNumber;
	
	private String email;
	
	private String websiteLink;
	
	private int techstack;
	
	private String info;
	
	private boolean status;
	
	
	private ClientAddressDTO clientAddressDTO;
	
	private List<WorkDTO> work;


}
