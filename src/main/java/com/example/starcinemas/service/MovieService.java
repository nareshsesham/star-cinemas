package com.example.starcinemas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.starcinemas.dto.MovieDto;
import com.example.starcinemas.dto.MovieRequestDto;
import com.example.starcinemas.entity.Movie;
import com.example.starcinemas.repository.MovieRepository;

@Service
public class MovieService {
	@Autowired
	private MovieRepository movieRepository;
	
	// add movie
	public MovieDto addMovie(MovieRequestDto requestDto) {

	    Movie movie = new Movie();

	    movie.setMovieName(requestDto.getMovieName());
	    movie.setTheatreName(requestDto.getTheatreName());
	    movie.setTotalSeats(requestDto.getTotalSeats());
	    movie.setAvailableSeats(requestDto.getTotalSeats());

	    Movie savedMovie = movieRepository.save(movie);

	    return new MovieDto(
	            savedMovie.getMovieId(),
	            savedMovie.getMovieName(),
	            savedMovie.getTheatreName(),
	            savedMovie.getAvailableSeats()
	    );
	}
	// get all movies
	
	public List<MovieDto> getAllMovies()
	{
		return movieRepository.findAll().stream().map(movie->new MovieDto(
				movie.getMovieId(),movie.getMovieName(),movie.getTheatreName(),movie.getAvailableSeats())).collect(Collectors.toList());

	}
	public void deleteMovie(Long movieId) {
	    movieRepository.deleteById(movieId);
	}
	
}
