package com.it.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.it.entities.Branch;


public interface BranchRepo extends JpaRepository<Branch, Integer>
{

}