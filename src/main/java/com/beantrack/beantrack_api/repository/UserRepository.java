package com.beantrack.beantrack_api.repository;

import com.beantrack.beantrack_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
