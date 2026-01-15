package com.hms.hostital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.hostital.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByEmail(String email);

}
