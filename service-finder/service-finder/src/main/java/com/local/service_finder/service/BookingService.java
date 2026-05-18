package com.local.service_finder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.local.service_finder.model.BookingEntity;
import com.local.service_finder.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository repo;

    public BookingEntity bookService(BookingEntity b) {

        if (b.getStatus() == null) {
            b.setStatus("Pending");
        }

        return repo.save(b);
    }
    public List<BookingEntity> getBookings(String username) {
        return repo.findByUsername(username);
    }

    public BookingEntity updateStatus(Long id) {

        BookingEntity b = repo.findById(id).orElse(null);

        if (b != null) {
            b.setStatus("Paid");
            return repo.save(b);
        }

        return null;
    }
}