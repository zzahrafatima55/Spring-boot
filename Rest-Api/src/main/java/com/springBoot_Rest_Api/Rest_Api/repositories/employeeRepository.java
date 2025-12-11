package com.springBoot_Rest_Api.Rest_Api.repositories;


import com.springBoot_Rest_Api.Rest_Api.Entities.employeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface employeeRepository extends JpaRepository<employeeEntity, Long> {
}

