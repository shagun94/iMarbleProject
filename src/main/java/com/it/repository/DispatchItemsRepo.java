package com.it.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.it.entities.DispatchItems;


public interface DispatchItemsRepo extends JpaRepository<DispatchItems, Integer>
{

}