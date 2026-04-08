package com.mentalhealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mentalhealth.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}