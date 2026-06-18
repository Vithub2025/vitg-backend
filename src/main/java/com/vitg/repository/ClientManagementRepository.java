package com.vitg.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vitg.entity.Client;

public interface ClientManagementRepository extends JpaRepository<Client, Integer>{

	Client findById(int id);
	Client findByPhoneNumber(String phoneNumber);
	
}
