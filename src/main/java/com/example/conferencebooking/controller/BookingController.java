package com.example.conferencebooking.controller;

import com.example.conferencebooking.model.User;
import com.example.conferencebooking.service.BookingService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @GetMapping("/")
    public String home(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("rooms", bookingService.getRooms());
        model.addAttribute("bookings", bookingService.getBookings());
        return "index";
    }

    @PostMapping("/book")
    public String bookRoom(@RequestParam int roomId,
                           @RequestParam String start,
                           @RequestParam String end,
                           HttpSession session,
                           Model model) {
        if (session.getAttribute("user") == null) return "redirect:/login";

        User user = (User) session.getAttribute("user");

        boolean success = bookingService.bookRoom(
                user.getId(),
                user.getName(),
                roomId,
                LocalDateTime.parse(start),
                LocalDateTime.parse(end)
        );

        model.addAttribute("rooms", bookingService.getRooms());
        model.addAttribute("bookings", bookingService.getBookings());
        model.addAttribute("message", success ? "Booking successful!" : "Booking failed (conflict).");
        return "index";
    }

    @PostMapping("/cancel")
    public String cancelBooking(@RequestParam int bookingId,
                                HttpSession session,
                                Model model) {
        if (session.getAttribute("user") == null) return "redirect:/login";
        User user = (User) session.getAttribute("user");

        boolean success = bookingService.cancelBooking(bookingId, user.getId());

        model.addAttribute("rooms", bookingService.getRooms());
        model.addAttribute("bookings", bookingService.getBookings());
        model.addAttribute("message", success ? "Booking cancelled!" : "Cancellation failed.");
        return "index";
    }
}

