package com.bankingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bankingsystem.entity.User;

public interface UserRepository
        extends JpaRepository<User, Long> {

    User findByUsername(String username);
}