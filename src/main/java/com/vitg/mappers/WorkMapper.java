package com.vitg.mappers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vitg.dto.WorkDTO;
import com.vitg.entity.Work;

@Component

public class WorkMapper {
	@Autowired
	private ModelMapper modelMapper;
	
	public WorkDTO workToWorkDTO(Work work) {
		return modelMapper.map(work,WorkDTO.class);
	}

	public Work workDTOToWork(WorkDTO workDTO) {

		return modelMapper.map(workDTO, Work.class);
	}

}
