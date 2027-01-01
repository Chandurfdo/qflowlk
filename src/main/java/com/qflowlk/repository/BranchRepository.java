package com.qflowlk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qflowlk.entity.Branch;

// Ready-made save, find and delete methods for branches.
// We don't need any extra queries yet.
public interface BranchRepository extends JpaRepository<Branch, Long> {
}