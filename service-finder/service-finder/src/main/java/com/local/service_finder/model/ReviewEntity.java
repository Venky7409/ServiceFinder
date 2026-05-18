package com.local.service_finder.model;

import jakarta.persistence.*;

@Entity
public class ReviewEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;
    private int rating;
    private String comment;

    // getters/setters
}