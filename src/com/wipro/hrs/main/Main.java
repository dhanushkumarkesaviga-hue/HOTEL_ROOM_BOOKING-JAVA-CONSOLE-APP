package com.wipro.hrs.main;
import java.util.ArrayList;
import com.wipro.hrs.entity.*;
import com.wipro.hrs.service.BookingService;
import com.wipro.hrs.util.*;
public class Main {
public static void main(String[] args) {
ArrayList<User> users = new ArrayList<>();
users.add(new User("U001", "Amit Patel", "9876543210"));
users.add(new User("U002", "Priya Singh", "9123456780"));
ArrayList<Room> rooms = new ArrayList<>();
rooms.add(new Room("R101", "Deluxe", 2500.0));
rooms.add(new Room("R202", "Suite", 4500.0));
ArrayList<Booking> bookings = new ArrayList<>();
BookingService service = new BookingService(users, rooms, bookings);
try {
Booking b1 = service.bookRoom("U001", "R101", "2025-09-10", "2025-09-12");
System.out.println("Booking Successful! ID: " + b1.getBookingId());
System.out.println("\n--- User Bookings (U001) ---"); 
service.printUserBookings("U001");
System.out.println("\nCancelling booking...");
service.cancelBooking(b1.getBookingId());
System.out.println("Booking Cancelled!");
} catch (InvalidUserException | RoomUnavailableException |
RoomNotFoundException | BookingNotFoundException |
BookingOperationException ex) {
System.out.println(ex);
}
catch (Exception ex) {
System.out.println("Unexpected Error: " + ex);
}
}
}


