package com.adopt.radius.repository;

import com.adopt.radius.entity.CustomerTimeBasePolicyMapping;
import com.adopt.radius.entity.MacAddressMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerTimBasePolicyMappingRepository extends JpaRepository<CustomerTimeBasePolicyMapping, Long>, QuerydslPredicateExecutor<CustomerTimeBasePolicyMapping> {
    List<CustomerTimeBasePolicyMapping> findCustomerTimeBasePolicyMappingByCustomerId(Long customerId);

}
