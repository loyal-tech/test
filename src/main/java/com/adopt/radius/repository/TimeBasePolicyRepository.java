package com.adopt.radius.repository;

import com.adopt.radius.entity.TimeBasePolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TimeBasePolicyRepository  extends JpaRepository<TimeBasePolicy , Long> {
}
