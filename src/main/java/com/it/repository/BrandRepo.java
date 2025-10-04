package com.it.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.it.entities.Brand;

@Repository
public interface BrandRepo extends JpaRepository<Brand, Integer> {

}
