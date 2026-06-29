package com.wipro.hrs.entity;

public class Room {
private String roomId;
private String roomType;
private double pricePerNight;
public String getRoomId() {
	return roomId;
}
public void setRoomId(String roomId) {
	this.roomId = roomId;
}
public String getRoomType() {
	return roomType;
}
public void setRoomType(String roomType) {
	this.roomType = roomType;
}
public double getPricePerNight() {
	return pricePerNight;
}
public Room(String roomId, String roomType, double pricePerNight) {
	super();
	this.roomId = roomId;
	this.roomType = roomType;
	this.pricePerNight = pricePerNight;
}
public void setPricePerNight(double pricePerNight) {
	this.pricePerNight = pricePerNight;
}


}
