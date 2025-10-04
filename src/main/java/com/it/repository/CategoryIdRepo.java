package com.it.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.it.entities.CategoryId;

@Repository
public interface CategoryIdRepo extends JpaRepository<CategoryId, Integer>
{

}