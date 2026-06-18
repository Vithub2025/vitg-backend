package com.vitg.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "client")
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name = "name")
	private String name;

	@Column(name = "phone_number",unique = true)
	private String phoneNumber;
	
	@Column(name = "alternate_phone_number",unique = true)
	private String alternatePhoneNumber;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "websiteLink")
	private String websiteLink;
	
	@Column(name = "techstack")
	private int techstack;
	
	@Column(name = "info")
	private String info;
	
	@Column(name = "Status")
	private boolean status;

	@OneToOne(mappedBy = "client", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private ClientAddress clientAddress;
	
	@OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Work> work;
}
