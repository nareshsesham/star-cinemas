package com.example.starcinemas.dto;

public class ViewerDto {
	private Long mobileNumber;
	private Long viewerId;
	private String name;
	private String ticketStatus;
	private Long bookedMovieId;
	public ViewerDto(Long mobileNumber,Long viewerId, String name, String ticketStatus, Long bookedMovieId) {
		super();
		this.mobileNumber=mobileNumber;
		this.viewerId = viewerId;
		this.name = name;
		this.ticketStatus = ticketStatus;
		this.bookedMovieId = bookedMovieId;
	}
	public Long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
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
