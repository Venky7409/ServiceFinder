package com.local.service_finder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.local.service_finder.model.BookingEntity;
import com.local.service_finder.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping
    public BookingEntity book(@RequestBody BookingEntity b) {
        return service.bookService(b);
    }

    @GetMapping("/{username}")
    public List<BookingEntity> get(@PathVariable String username) {
        return service.getBookings(username);
    }
    @PutMapping("/{id}")
    public BookingEntity pay(@PathVariable Long id) {
        return service.updateStatus(id);
    }
}