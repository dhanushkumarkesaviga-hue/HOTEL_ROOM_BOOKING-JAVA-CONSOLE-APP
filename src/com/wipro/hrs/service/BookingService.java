package com.wipro.hrs.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;

import com.wipro.hrs.entity.Booking;
import com.wipro.hrs.entity.Room;
import com.wipro.hrs.entity.User;
import com.wipro.hrs.util.BookingNotFoundException;
import com.wipro.hrs.util.InvalidUserException;
import com.wipro.hrs.util.RoomNotFoundException;
import com.wipro.hrs.util.RoomUnavailableException;

public class BookingService {

    ArrayList<User> users;
    ArrayList<Room> rooms;
    ArrayList<Booking> bookings;

    // Constructor
    public BookingService(ArrayList<User> users,
                          ArrayList<Room> rooms,
                          ArrayList<Booking> bookings) {

        this.users = users;
        this.rooms = rooms;
        this.bookings = bookings;
    }

    // Validate User
    public boolean validateUser(String userId)
            throws InvalidUserException {

        for (User user : users) {

            if (user.getUserId().equals(userId)) {
                return true;
            }
        }

        throw new InvalidUserException(
                "User ID not found");
    }

    // Find Room
    public Room findRoom(String roomId)
            throws RoomNotFoundException {

        for (Room room : rooms) {

            if (room.getRoomId().equals(roomId)) {
                return room;
            }
        }

        throw new RoomNotFoundException(
                "Room ID not found");
    }

    // Check Room Availability
    public boolean checkRoomAvailability(
            String roomId,
            String checkIn,
            String checkOut)
            throws RoomUnavailableException {

        for (Booking booking : bookings) { 

            if (booking.getRoomId().equals(roomId)) {

                if (!(checkOut.compareTo(
                        booking.getCheckInDate()) <= 0 ||

                      checkIn.compareTo(
                        booking.getCheckOutDate()) >= 0)) {

                    throw new RoomUnavailableException(
                            "Room already booked!");
                }
            }
        }

        return true;
    }

    // Calculate Fare
    public double calculateFare(Room room,
                                String checkIn,
                                String checkOut) {

        LocalDate inDate =
                LocalDate.parse(checkIn);

        LocalDate outDate =
                LocalDate.parse(checkOut);

        long days =
                ChronoUnit.DAYS.between(
                        inDate,
                        outDate);

        return days * room.getPricePerNight();
    }

    // Book Room
    public Booking bookRoom(String userId,
                            String roomId,
                            String checkIn,
                            String checkOut)
            throws Exception {

        // validate user
        validateUser(userId);

        // find room
        Room room = findRoom(roomId);

        // check availability
        checkRoomAvailability(
                roomId,
                checkIn,
                checkOut);

        // calculate fare
        double totalFare =
                calculateFare(
                        room,
                        checkIn,
                        checkOut);

        // generate booking ID
        String bookingId =
                "B" + (bookings.size() + 1);

        // create booking object
        Booking booking = new Booking(
                bookingId,
                userId,
                roomId,
                checkIn,
                checkOut,
                totalFare
        );

        // add booking
        bookings.add(booking);

        return booking;
    }

    // Cancel Booking
    public void cancelBooking(String bookingId)
            throws BookingNotFoundException {

        Iterator<Booking> iterator =
                bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.getBookingId()
                    .equals(bookingId)) {

                iterator.remove();

                System.out.println(
                        "Booking cancelled successfully");

                return;
            }
        }

        throw new BookingNotFoundException(
                "Booking ID not found");
    }

    // Print User Bookings
    public void printUserBookings(
            String userId) {

        boolean found = false;

        for (Booking booking : bookings) {

            if (booking.getUserId()
                    .equals(userId)) {

                System.out.println(
                        "Booking ID : "
                        + booking.getBookingId());

                System.out.println(
                        "Room ID : "
                        + booking.getRoomId());

                System.out.println(
                        "Check In : "
                        + booking.getCheckInDate());

                System.out.println(
                        "Check Out : "
                        + booking.getCheckOutDate());

                System.out.println(
                        "Total Fare : "
                        + booking.getTotalFare());

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No bookings found");
        }
    }
}