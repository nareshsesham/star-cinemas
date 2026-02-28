package com.example.starcinemas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.starcinemas.dto.ViewerDto;
import com.example.starcinemas.entity.Viewer;
import com.example.starcinemas.repository.ViewerRepository;

@Service
public class ViewerService {
	
	@Autowired
	private ViewerRepository viewerRepository;
	
	//add viewer
	public Viewer addViewer(Viewer viewer)
	{
		viewer.setTicketStatus("not booked");
		return viewerRepository.save(viewer);
	}
	
	//get all viewer
	public List<ViewerDto> getAllViewers()
	{
		return viewerRepository.findAll().stream().map(viewer -> new  ViewerDto(viewer.getMobileNumber(),viewer.getViewerId(),viewer.getName(),viewer.getTicketStatus(),viewer.getBookedMovieId())).collect(Collectors.toList());
	}
	public void deleteViewer(Long viewerId) {
	    viewerRepository.deleteById(viewerId);
	}
	
	

}
