package com.edutech.progressive.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edutech.progressive.entity.User;

public interface UserRepository extends JpaRepository<User,Integer>{
    public User findByUsername(String username);
    public User findByEmail(String email);
}
