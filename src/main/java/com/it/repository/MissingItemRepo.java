package com.it.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.it.entities.MissingItem;

@Repository
public interface MissingItemRepo extends JpaRepository<MissingItem, Integer>
{

}