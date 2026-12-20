package com.beantrack.beantrack_api.repository;

import com.beantrack.beantrack_api.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
}
