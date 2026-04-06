package com.adopt.radius.repository;

import com.adopt.radius.entity.CoaDMProfileAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CoaDMProfileAttributeRepository extends JpaRepository<CoaDMProfileAttribute, Long>,QuerydslPredicateExecutor<CoaDMProfileAttribute> {
    List<CoaDMProfileAttribute> findCoaDMProfileAttributeByCoaDMProfileId(Long coaDMProfileId);
}
