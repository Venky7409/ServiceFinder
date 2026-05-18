package com.local.service_finder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.local.service_finder.model.ReviewEntity;
import com.local.service_finder.repository.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository repo;

    public ReviewEntity addReview(ReviewEntity r) {
        return repo.save(r);
    }

    public List<ReviewEntity> getByService(String serviceName) {
        return repo.findByServiceName(serviceName);
    }
}