package com.local.service_finder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.local.service_finder.model.ServiceEntity;
import com.local.service_finder.service.ServiceService;

@RestController
@RequestMapping("/api/services")
@CrossOrigin
public class ServiceController {

    @Autowired
    private ServiceService service;

    @GetMapping
    public List<ServiceEntity> getAll() {
        return service.getAllServices();
    }

    @GetMapping("/category/{cat}")
    public List<ServiceEntity> getByCategory(@PathVariable String cat) {
        return service.getByCategory(cat);
    }

    @PostMapping
    public ServiceEntity add(@RequestBody ServiceEntity s) {
        return service.addService(s);
    }
}