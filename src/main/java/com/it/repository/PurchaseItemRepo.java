package com.it.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.it.entities.PurchaseItems;

@Repository
public interface PurchaseItemRepo extends JpaRepository<PurchaseItems, Integer> {

}
