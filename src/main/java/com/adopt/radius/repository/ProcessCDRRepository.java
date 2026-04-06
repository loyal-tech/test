package com.adopt.radius.repository;

import com.adopt.radius.entity.AcctCdr;
import com.adopt.radius.entity.ProcessCDR;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessCDRRepository extends JpaRepository<ProcessCDR, Integer>, QuerydslPredicateExecutor<ProcessCDR> {

}
