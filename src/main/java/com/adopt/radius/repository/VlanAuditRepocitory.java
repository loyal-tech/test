package com.adopt.radius.repository;

import com.adopt.radius.entity.StaffUserBusinessUnitMapping;
import com.adopt.radius.entity.VlanAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface VlanAuditRepocitory extends JpaRepository<VlanAudit,Long>, QuerydslPredicateExecutor<VlanAudit> {
}
