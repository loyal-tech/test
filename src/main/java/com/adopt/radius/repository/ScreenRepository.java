package com.adopt.radius.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adopt.radius.entity.Screens;

@Repository
public interface ScreenRepository extends JpaRepository<Screens, Long> {
	
}
