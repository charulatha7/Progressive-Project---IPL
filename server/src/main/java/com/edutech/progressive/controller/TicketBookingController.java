package com.edutech.progressive.controller;

import com.edutech.progressive.entity.TicketBooking;
import com.edutech.progressive.service.TicketBookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController 
@RequestMapping ("/ticket")
public class TicketBookingController {
    @Autowired 
    private TicketBookingService ticketBookingService;
    @GetMapping 
    public ResponseEntity<List<TicketBooking>> getAllBookings() {
        return ResponseEntity.ok(ticketBookingService.getAllTicketBookings());
    }
    @PostMapping
    public ResponseEntity<Integer> createBooking(@RequestBody TicketBooking ticketBooking) {
        return ResponseEntity.status(201).body(ticketBookingService.createBooking(ticketBooking));
    }
    @DeleteMapping ("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(@PathVariable int bookingId) {
        ticketBookingService.cancelBooking(bookingId);
        return ResponseEntity.status(204).body(null);
    }
    @GetMapping ("/user/{email}")
    public ResponseEntity<List<TicketBooking>> getBookingsByUserEmail(@PathVariable String email) {
        return ResponseEntity.ok(ticketBookingService.getBookingsByUserEmail(email));
    }
}
