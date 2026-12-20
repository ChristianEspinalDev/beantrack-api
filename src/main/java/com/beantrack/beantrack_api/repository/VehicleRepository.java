package com.beantrack.beantrack_api.repository;

import com.beantrack.beantrack_api.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
