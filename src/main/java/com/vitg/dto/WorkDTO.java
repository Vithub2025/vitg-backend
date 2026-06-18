package com.vitg.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class WorkDTO {
	
	private String title;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private int clientId; 

}
