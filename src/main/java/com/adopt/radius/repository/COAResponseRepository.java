package com.adopt.radius.repository;

import com.adopt.radius.entity.COAResponse;
import com.adopt.radius.entity.VLANManagement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface COAResponseRepository extends JpaRepository<COAResponse, Integer>, QuerydslPredicateExecutor<COAResponse> {

}
