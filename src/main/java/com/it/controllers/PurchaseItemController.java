package com.it.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.it.entities.PurchaseItems;
import com.it.repository.PurchaseItemRepo;

@RestController
@RequestMapping("/PurchaseItem")
public class PurchaseItemController {
	
	@Autowired
	private PurchaseItemRepo purchaseItemRepository;
	
	@GetMapping
	public PurchaseItems getPurchaseItem() {
		purchaseItemRepository.find
	}

}
