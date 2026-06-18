package com.vitg.service;

import java.util.List;

import com.vitg.dto.ClientDTO;


public interface ClientService {
	
	public ClientDTO createClient(ClientDTO clientManagementDTO);
	public ClientDTO getClientById(int id);
	public ClientDTO updateClient (ClientDTO clientManagementDTO);
	public List<ClientDTO> getAllClients();
	public ClientDTO findByPhoneNumber(String phoneNumber);
	public void deleteById(int id);

}
