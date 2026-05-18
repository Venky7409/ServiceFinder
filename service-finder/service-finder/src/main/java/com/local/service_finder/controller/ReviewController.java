package com.local.service_finder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.local.service_finder.model.ReviewEntity;
import com.local.service_finder.service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin
public class ReviewController {

    @Autowired
    private ReviewService service;

    // Add review
    @PostMapping
    public ReviewEntity add(@RequestBody ReviewEntity r) {
        return service.addReview(r);
    }

    // Get reviews by service
    @GetMapping("/{serviceName}")
    public List<ReviewEntity> get(@PathVariable String serviceName) {
        return service.getByService(serviceName);
    }
}