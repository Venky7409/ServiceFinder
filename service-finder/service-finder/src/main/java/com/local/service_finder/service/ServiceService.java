package com.local.service_finder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.local.service_finder.model.ServiceEntity;
import com.local.service_finder.repository.ServiceRepository;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository repo;

    public List<ServiceEntity> getAllServices() {
        return repo.findAll();
    }

    public List<ServiceEntity> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public ServiceEntity addService(ServiceEntity s) {
        return repo.save(s);
    }
}