package com.example.starcinemas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.starcinemas.entity.Movie;
import com.example.starcinemas.entity.Viewer;
import com.example.starcinemas.repository.MovieRepository;
import com.example.starcinemas.repository.ViewerRepository;

import jakarta.transaction.Transactional;
@Transactional
@Service
public class BookingService {
	@Autowired
	private MovieRepository movieRepository;
	@Autowired
	private ViewerRepository viewerRepository;
	
	
	
	public String bookTicket(Long viewerId, Long movieId)
	{
		Viewer viewer = viewerRepository.findById(viewerId)
                .orElseThrow(() -> new RuntimeException("Viewer not found"));
		 Movie movie = movieRepository.findById(movieId)
	                .orElseThrow(() -> new RuntimeException("Movie not found"));

	        if (movie.getAvailableSeats() <= 0) {
	            throw new RuntimeException("No seats available");
	        }

	        movie.setAvailableSeats(movie.getAvailableSeats() - 1);

	        viewer.setTicketStatus("BOOKED");
	        viewer.setBookedMovieId(movieId);

	        movieRepository.save(movie);
	        viewerRepository.save(viewer);

	        return "Ticket booked successfully!";
	}
	public String cancelTicket(Long viewerId) {

        Viewer viewer = viewerRepository.findById(viewerId)
                .orElseThrow(() -> new RuntimeException("Viewer not found"));

        if (!"BOOKED".equals(viewer.getTicketStatus())) {
            throw new RuntimeException("Ticket is not booked");
        }

        Movie movie = movieRepository.findById(viewer.getBookedMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        movie.setAvailableSeats(movie.getAvailableSeats() + 1);

        viewer.setTicketStatus("CANCELLED");
        viewer.setBookedMovieId(null);

        movieRepository.save(movie);
        viewerRepository.save(viewer);

        return "Ticket cancelled successfully!";
    }
}
