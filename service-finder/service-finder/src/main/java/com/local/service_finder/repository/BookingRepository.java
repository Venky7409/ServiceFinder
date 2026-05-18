package com.local.service_finder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.local.service_finder.model.BookingEntity;
import java.util.List;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    List<BookingEntity> findByUsername(String username);
}