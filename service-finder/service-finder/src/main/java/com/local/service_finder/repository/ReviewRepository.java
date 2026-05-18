package com.local.service_finder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.local.service_finder.model.ReviewEntity;

public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {

    List<ReviewEntity> findByServiceName(String serviceName);
}