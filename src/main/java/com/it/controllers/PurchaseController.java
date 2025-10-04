package com.it.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.it.entities.Purchase;
import com.it.repository.PurchaseRepo;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {
	
	@Autowired
	private PurchaseRepo purchaseRepository;
	
	@GetMapping
	public List<Purchase> getAllPurchases(){
		
		return purchaseRepository.findAll();
		
	}
	
	@GetMapping("/{id}")
	public Optional<Purchase> getPurchaseById(@PathVariable Integer id){
		
		return purchaseRepository.findById(id);
		
	}
	
	
	@PostMapping
	public Purchase addProduct(@RequestBody Purchase purchase) {
		
		return purchaseRepository.save(purchase);
	}
	
	@PutMapping("/{id}")
	public Purchase updatePurchase(@PathVariable Integer id ,@RequestBody Purchase purchase){
		
		Optional<Purchase> purchas =  purchaseRepository.findById(id);
		
		if(purchas.isPresent()) {
			
			Purchase pr = purchas.get();
			
			pr.setBillAmount(purchase.getBillAmount());
			pr.setClientId(purchase.getClientId());
			pr.setInvoiceNumber(purchase.getInvoiceNumber());
			pr.setPurchaseDate(purchase.getPurchaseDate());
			
			return purchaseRepository.save(pr);
		}
		else {
			return null;
		}
	}
		
		@DeleteMapping("/{id}")
		public String deletePurchase(@PathVariable Integer id) {
			
			purchaseRepository.deleteById(id);
			return "purchase deleted by id " + id;
			
			
		
		
		
	}
	
	
	

}
