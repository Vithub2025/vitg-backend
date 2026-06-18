package com.vitg.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vitg.dto.ClientDTO;
import com.vitg.dto.WorkDTO;
import com.vitg.entity.Client;
import com.vitg.entity.Work;
import com.vitg.mappers.ClientMapper;
import com.vitg.mappers.WorkMapper;
import com.vitg.repository.ClientManagementRepository;
import com.vitg.repository.WorkRepository;
import com.vitg.service.ClientService;

@Service
public class ClientServiceImpl implements ClientService {

	@Autowired
	private ClientManagementRepository clientManagementRepository;

	@Autowired
	private ClientMapper clientMapper;

	@Autowired
	private WorkMapper workMapper;

	@Autowired
	private WorkRepository workRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public ClientDTO createClient(ClientDTO clientDTO) {
		Client client = clientMapper.clientDTOToClient(clientDTO);

		// Set the bidirectional relationship explicitly
		if (client.getClientAddress() != null) {
			client.getClientAddress().setClient(client);
		}

		// Save client first (without work)
		// Client savedClient = clientManagementRepository.save(client);

		Client clientResponse = clientManagementRepository.save(client);
		ClientDTO clientResponseDTO = clientMapper.clientToClientDTO(clientResponse);

		// Save works, if present
//	    if (clientDTO.getWork() != null && !clientDTO.getWork().isEmpty()) {
//	        for (WorkDTO workDTO : clientDTO.getWork()) {
//	            Work work = workMapper.workDTOToWork(workDTO);
//	            work.setClient(savedClient);
//	            workRepository.save(work);
//	        }
//	    }

		// return clientMapper.clientToClientDTO(savedClient);
		return clientResponseDTO;
	}

	@Override
	public ClientDTO getClientById(int id) {
		Client client = clientManagementRepository.findById(id);
		ClientDTO clientDTO = clientMapper.clientToClientDTO(client);
		return clientDTO;
	}

	@Override
	public void deleteById(int id) {
		clientManagementRepository.deleteById(id);
	}

	@Override
	public ClientDTO updateClient(ClientDTO clientDTO) {
		Client client = clientMapper.clientDTOToClient(clientDTO);

		// Set the bidirectional relationship explicitly
		if (client.getClientAddress() != null) {
			client.getClientAddress().setClient(client);
		}

		Client clientResponse = clientManagementRepository.save(client);
		ClientDTO clientResponseDTO = clientMapper.clientToClientDTO(clientResponse);

		return clientResponseDTO;
	}

	@Override
	public List<ClientDTO> getAllClients() {
		List<Client> clientList = clientManagementRepository.findAll();

		List<ClientDTO> clientDTOList = new ArrayList<>();

		for (Client client : clientList) {
			ClientDTO clientDTO = modelMapper.map(client, ClientDTO.class);
			clientDTOList.add(clientDTO);
		}

		return clientDTOList;
	}

	@Override
	public ClientDTO findByPhoneNumber(String phoneNumber) {
		Client client = clientManagementRepository.findByPhoneNumber(phoneNumber);
		return modelMapper.map(client, ClientDTO.class);
	}

}
