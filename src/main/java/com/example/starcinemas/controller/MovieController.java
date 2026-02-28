package com.example.starcinemas.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.starcinemas.dto.MovieDto;
import com.example.starcinemas.dto.MovieRequestDto;
import com.example.starcinemas.entity.Movie;
import com.example.starcinemas.service.MovieService;

import jakarta.validation.Valid;
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/movies")
public class MovieController {
	@Autowired
	private MovieService movieService;
	 @PostMapping
	 public ResponseEntity<MovieDto> addMovie(
	         @Valid @RequestBody MovieRequestDto requestDto) {

	     MovieDto savedMovie = movieService.addMovie(requestDto);

	     return ResponseEntity.status(HttpStatus.CREATED).body(savedMovie);
	 }
	 @GetMapping
	 public ResponseEntity<List<MovieDto>> getAllMovies() {

	     List<MovieDto> movies = movieService.getAllMovies();

	     return ResponseEntity.ok(movies);
	 }
	 @DeleteMapping("/{id}")
	 public ResponseEntity<String> deleteMovie(@PathVariable Long id) {
	     movieService.deleteMovie(id);
	     return ResponseEntity.ok("Movie deleted successfully");
	 }

}
