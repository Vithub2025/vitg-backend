package com.vitg.serviceimpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vitg.dto.WorkDTO;
import com.vitg.entity.Client;
import com.vitg.entity.Work;
import com.vitg.mappers.WorkMapper;
import com.vitg.repository.ClientManagementRepository;
import com.vitg.repository.WorkRepository;
import com.vitg.service.WorkService;

@Service
public class WorkServiceImpl implements WorkService {

	@Autowired
	private ClientManagementRepository clientManagementRepository;

	@Autowired
	private WorkMapper workMapper;

	@Autowired
	private WorkRepository workRepository;

	@Override
	public WorkDTO createWork(WorkDTO dto) {
		Work work = workMapper.workDTOToWork(dto);

		Client client = clientManagementRepository.findById(dto.getClientId());
		if (client == null) {
			throw new RuntimeException("Client not found with ID: " + dto.getClientId());
		}

		work.setClient(client);

		Work saved = workRepository.save(work);

		return workMapper.workToWorkDTO(saved);
	}

	@Override
	public List<WorkDTO> getWorkByClientId(int clientId) {

		List<Work> work = workRepository.findByClientId(clientId);
		return work.stream().map(workMapper::workToWorkDTO).collect(Collectors.toList());

	}

}
