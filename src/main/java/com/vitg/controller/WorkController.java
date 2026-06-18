package com.vitg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vitg.dto.WorkDTO;
import com.vitg.service.WorkService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/work")
public class WorkController {
	
	@Autowired
	private WorkService workService;
	
	@PostMapping
    public ResponseEntity<WorkDTO> createWork(@RequestBody WorkDTO dto) {
        return ResponseEntity.ok(workService.createWork(dto));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<WorkDTO>> getWorkByClient(@PathVariable int clientId) {
        return ResponseEntity.ok(workService.getWorkByClientId(clientId));
    }
	

}
