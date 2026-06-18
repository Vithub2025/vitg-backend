package com.vitg.mappers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vitg.dto.ClientDTO;
import com.vitg.entity.Client;

@Component
public class ClientMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public ClientDTO clientToClientDTO(Client client) {
		return modelMapper.map(client,ClientDTO.class);
	}

	public Client clientDTOToClient(ClientDTO clientDTO) {

		return modelMapper.map(clientDTO, Client.class);
	}

}
