package com.example.ThymeleafProject1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ThymeleafProject1.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}