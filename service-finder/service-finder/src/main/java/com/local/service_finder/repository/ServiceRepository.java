package com.local.service_finder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.local.service_finder.model.ServiceEntity;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {

	List<ServiceEntity> findByCategory(String category);

}