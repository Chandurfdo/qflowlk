package com.qflowlk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qflowlk.entity.ServiceType;

// Ready-made methods for services (Eye Clinic, Dental and so on).
public interface ServiceTypeRepository extends JpaRepository<ServiceType, Long> {

    // Lists all services that belong to one branch and are currently open.
    List<ServiceType> findByBranchIdAndActiveTrue(Long branchId);
}