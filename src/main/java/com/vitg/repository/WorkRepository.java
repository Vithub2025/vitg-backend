package com.vitg.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vitg.entity.Work;

public interface WorkRepository extends JpaRepository<Work, Integer> {
	
	List<Work> findByClientId(int clientId);
	

}
