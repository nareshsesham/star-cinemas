package com.example.starcinemas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class MovieRequestDto {
	@NotBlank(message="movie name cannot be empty")
	private String movieName;
	@NotBlank(message="theatre name can not be empty")
	private String theatreName;
	@Positive(message="total seats must be positive")
	private int totalSeats;
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public String getTheatreName() {
		return theatreName;
	}
	public void setTheatreName(String theatreName) {
		this.theatreName = theatreName;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	
	
	
	

}
