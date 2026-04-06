package com.adopt.radius.repository;

import com.adopt.radius.entity.Role;
import com.adopt.radius.entity.SchedularAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchedularAuditRepository extends JpaRepository<SchedularAudit, Long> {

}
