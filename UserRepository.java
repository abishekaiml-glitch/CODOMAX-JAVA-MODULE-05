package com.codomax.codomaxmodule5.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codomax.codomaxmodule5.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}