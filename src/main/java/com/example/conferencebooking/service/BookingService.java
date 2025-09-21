package com.example.conferencebooking.service;

import com.example.conferencebooking.model.Booking;
import com.example.conferencebooking.model.Room;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class BookingService {
    private final List<Room> rooms = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private int bookingCounter = 1;

    public BookingService() {
        // sample rooms
        rooms.add(new Room(1, "Room A", 10));
        rooms.add(new Room(2, "Room B", 20));
        rooms.add(new Room(3, "Room C", 15));
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public boolean bookRoom(int userId, String userName, int roomId, LocalDateTime start, LocalDateTime end) {
        for (Booking b : bookings) {
            if (b.getRoomId() == roomId &&
                ((start.isBefore(b.getEndTime()) && end.isAfter(b.getStartTime())))) {
                return false; // conflict
            }
        }
        bookings.add(new Booking(bookingCounter++, roomId, userId, userName, start, end));
        return true;
    }

    public boolean cancelBooking(int bookingId, int userId) {
        return bookings.removeIf(b -> b.getId() == bookingId && b.getUserId() == userId);
    }
}
