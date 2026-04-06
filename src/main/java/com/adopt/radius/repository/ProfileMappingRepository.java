package com.adopt.radius.repository;

import com.adopt.radius.entity.ProfileMapping;
import com.adopt.radius.entity.RadiusProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfileMappingRepository extends JpaRepository<ProfileMapping, Long>, QuerydslPredicateExecutor<ProfileMapping> {
     List<ProfileMapping> findByProfileId(Long profileId);

}
