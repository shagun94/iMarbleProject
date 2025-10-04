package com.it.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.it.entities.Sales;

@Repository
public interface SalesRepo extends JpaRepository<Sales, Integer>{

}
