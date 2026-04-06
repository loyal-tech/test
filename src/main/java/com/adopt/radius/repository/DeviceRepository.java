package com.adopt.radius.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.adopt.radius.entity.Device;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long>,QuerydslPredicateExecutor<Device>
{
	Optional<Device> findByDeviceProfileName(String name);
	Optional<Device> findByDeviceProfileNameAndMvnoId(String name, Integer mvnoId);

}
