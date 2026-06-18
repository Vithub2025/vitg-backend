package com.vitg.service;

import java.util.List;

import com.vitg.dto.WorkDTO;

public interface WorkService {
	    WorkDTO createWork(WorkDTO dto);
	    List<WorkDTO> getWorkByClientId(int clientId);

}
