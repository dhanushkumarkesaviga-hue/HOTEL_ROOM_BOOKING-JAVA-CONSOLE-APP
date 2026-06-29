package com.wipro.hrs.util;

public class BookingOperationException extends Exception{
public BookingOperationException(String message) {
	super(message);
}
@Override
public  String toString() {
	return "booking fail due to issue like invalid date,room type or any other issues";}
}
