package com.example.starcinemas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.starcinemas.dto.ViewerDto;
import com.example.starcinemas.entity.Viewer;
import com.example.starcinemas.service.ViewerService;
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/viewers")
public class ViewerController {
	@Autowired
	private ViewerService viewerService;
	
	@PostMapping
    public ResponseEntity<Viewer> addViewer(@RequestBody Viewer viewer) {

        Viewer savedViewer = viewerService.addViewer(viewer);

        return new ResponseEntity<>(savedViewer, HttpStatus.CREATED);
    }
	
	 @GetMapping
	 public ResponseEntity<List<ViewerDto>> getAllViewers() {

	        List<ViewerDto> viewers = viewerService.getAllViewers();

	        return ResponseEntity.ok(viewers);
	 }
	 @DeleteMapping("/{id}")
	 public ResponseEntity<String> deleteViewer(@PathVariable Long id) {
	     viewerService.deleteViewer(id);
	     return ResponseEntity.ok("Viewer deleted successfully");
	 }

}
