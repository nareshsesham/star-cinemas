package com.example.starcinemas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.starcinemas.service.BookingService;
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/booking")
public class BookingController {
	@Autowired
	private BookingService bookingService;
	@PostMapping
	public ResponseEntity<String> bookTicket(
	        @RequestParam Long viewerId,
	        @RequestParam Long movieId) {

	    return ResponseEntity.ok(
	            bookingService.bookTicket(viewerId, movieId));
	}
	@PostMapping("/cancel")
	public ResponseEntity<String> cancelTicket(
	        @RequestParam Long viewerId) {

	    return ResponseEntity.ok(
	            bookingService.cancelTicket(viewerId));
	}
	
}
