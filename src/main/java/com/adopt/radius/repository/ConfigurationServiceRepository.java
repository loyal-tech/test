package com.adopt.radius.repository;

import com.adopt.radius.entity.Client;
import com.adopt.radius.entity.ConfigurationService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConfigurationServiceRepository extends JpaRepository<ConfigurationService, Long>, QuerydslPredicateExecutor<ConfigurationService> {

    Optional<ConfigurationService> findByNameAndMvnoId(String name, Integer mvnoId);

    @Query(value = "SELECT MAX(m.id) FROM ConfigurationService m")
    Integer findlast();
}
