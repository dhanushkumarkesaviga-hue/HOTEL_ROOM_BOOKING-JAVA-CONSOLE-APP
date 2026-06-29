package com.wipro.hrs.entity;

public class Booking {
private String bookingId;
private String userId;
private String roomId;
private String checkInDate;
private String checkOutDate;
private double totalFare;

public Booking(String bookingId, String userId, String roomId, String checkInDate, String checkOutDate,
		double totalFare) {
	super();
	this.bookingId = bookingId;
	this.userId = userId;
	this.roomId = roomId;
	this.checkInDate = checkInDate;
	this.checkOutDate = checkOutDate;
	this.totalFare = totalFare;
}
public String getBookingId() {
	return bookingId;
}
public void setBookingId(String bookingId) {
	this.bookingId = bookingId;
}
public String getUserId() {
	return userId;
}
public void setUserId(String userId) {
	this.userId = userId;
}
public String getRoomId() {
	return roomId;
}
public void setRoomId(String rooomId) {
	this.roomId = rooomId;
}
public String getCheckInDate() {
	return checkInDate;
}
public void setCheckInDate(String checkInDate) {
	this.checkInDate = checkInDate;
}
public String getCheckOutDate() {
	return checkOutDate;
}
public void setCheckOutDate(String checkOutDate) {
	this.checkOutDate = checkOutDate;
}
public double getTotalFare() {
	return totalFare;
}
public void setTotalFare(double totalFare) {
	this.totalFare = totalFare;
}
}
