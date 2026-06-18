package com.vitg.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vitg.dto.ClientDTO;
import com.vitg.entity.User;
import com.vitg.exception.BadRequestException;
import com.vitg.repository.ClientManagementRepository;
import com.vitg.repository.UserRepository;
import com.vitg.service.ClientService;

@RestController
@CrossOrigin
@RequestMapping("/api/cm")
public class ClientManagementController {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ClientManagementRepository clientManagementRepository;
	
	@Autowired
	private ClientService clientManagementService;
	
	// Create client
	
	@PostMapping()
	public ResponseEntity<ClientDTO> createClient(@RequestBody ClientDTO clientDTO) {
		ClientDTO clientManagementDTOResponse = clientManagementService.createClient(clientDTO);
		return new ResponseEntity<>(clientManagementDTOResponse, HttpStatus.CREATED);
	}
	
	
	// Get clientById
	
	@GetMapping("/{id}")
	public ResponseEntity<ClientDTO> getClientById(@PathVariable(value = "id") int id) { 
		ClientDTO clientDTO = clientManagementService.getClientById(id);
		return new ResponseEntity<>(clientDTO, HttpStatus.OK);
	} 
	
	// Update client
	
	@PutMapping("/editClient")
	public ResponseEntity<ClientDTO> updateClient(@RequestBody @Valid ClientDTO clientDTO) throws BadRequestException {
		

		if (!clientManagementRepository.existsById(clientDTO.getId())) {
			throw new BadRequestException("Failed to update ClientInfo ");
		}
		
		User user = userRepository.findByPhoneNumber(clientDTO.getPhoneNumber());
		if (user == null) {
			throw new BadRequestException("User not found with phone number: " + clientDTO.getPhoneNumber());
		}
	
		userRepository.save(user);
		clientDTO.setStatus(true);
		clientDTO = clientManagementService.updateClient(clientDTO);

		return new ResponseEntity<>(clientDTO, HttpStatus.OK);
	}
	
	// Get Allclients
	
	@GetMapping("/getAllClients")
	public List<ClientDTO> getAllClientManagements() {
		return clientManagementService.getAllClients();
	}
	
	//delete client 
	@DeleteMapping("/{id}")
	public void deleteClient(int id)
	{
		clientManagementService.deleteById(id);
	}
	
	/*
	 * @GetMapping("/{phoneNumber}") public ResponseEntity<ClientDTO>
	 * findByPhoneNumber(@PathVariable(value= "phoneNumber") String phoneMNumber){
	 * ClientDTO clientDTO =
	 * clientManagementService.findByPhoneNumber(phoneMNumber); return new
	 * ResponseEntity<>(clientDTO, HttpStatus.OK); }
	 */
	

}
