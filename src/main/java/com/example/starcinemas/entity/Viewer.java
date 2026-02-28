package com.example.starcinemas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="viewer")
public class Viewer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long viewerId;

    private String name;
    private long mobileNumber;

    private String ticketStatus;
    private Long bookedMovieId;
	public Viewer() {
	}
	public Viewer(Long viewerId, String name, long mobileNumber, String ticketStatus, Long bookedMovieId) {
		super();
		this.viewerId = viewerId;
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.ticketStatus = ticketStatus;
		this.bookedMovieId = bookedMovieId;
	}
	public Long getViewerId() {
		return viewerId;
	}
	public void setViewerId(Long viewerId) {
		this.viewerId = viewerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getTicketStatus() {
		return ticketStatus;
	}
	public void setTicketStatus(String ticketStatus) {
		this.ticketStatus = ticketStatus;
	}
	public Long getBookedMovieId() {
		return bookedMovieId;
	}
	public void setBookedMovieId(Long bookedMovieId) {
		this.bookedMovieId = bookedMovieId;
	}
    
    

}
