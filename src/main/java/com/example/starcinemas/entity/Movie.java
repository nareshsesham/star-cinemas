package com.example.starcinemas.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name="movie")
public class Movie { 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long movieId;
	@NotBlank(message="movie name cannot be empty")
    private String movieName;
	@NotBlank(message="theatre name cannot be empty")
    private String theatreName;
	@Positive(message="total seats must be positive")
    private int totalSeats;
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)	
    private int availableSeats;
    
	public Movie() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Movie(Long movieId, String movieName, String theatreName, int totalSeats, int availableSeats) {
		super();
		this.movieId = movieId;
		this.movieName = movieName;
		this.theatreName = theatreName;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
	}

	public Long getMovieId() {
		return movieId;
	}

	public void setMovieId(Long movieId) {
		this.movieId = movieId;
	}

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

	public int getAvailableSeats() {
		return availableSeats;
	}

	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	
	
    
    

}
