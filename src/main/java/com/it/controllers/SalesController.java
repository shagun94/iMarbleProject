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

import com.it.entities.Sales;
import com.it.repository.SalesRepo;

@RestController
@RequestMapping("/Sales")
public class SalesController {

	@Autowired
	private SalesRepo salesRepository;
	
	@GetMapping
	public List<Sales> getSales(){
		return salesRepository.findAll();
	}
	
	@GetMapping("{/id}")
	public Optional<Sales> getSalesById(@PathVariable Integer id){
		return salesRepository.findById(id);
	}
	
	@PostMapping
	public Sales addSales(@RequestBody Sales sales) {
		
		return salesRepository.save(sales);
	}
	
	@PutMapping("{/id}")
	public Sales updateSales(@PathVariable Integer id, @RequestBody Sales sales) {
		
		Optional<Sales> sal = salesRepository.findById(id);
		if(sal.isPresent()) {
			
			Sales sa = sal.get();
			
			sa.setBillAmount(sales.getBillAmount());
			sa.setBranchid(sales.getBranchid());
			sa.setClientid(sales.getClientid());
			sa.setInvoiceNumber(sales.getInvoiceNumber());
			sa.setSalesDate(sales.getSalesDate());
			sa.setSalestype(sales.getSalestype());
			sa.setStatus(sales.isStatus());
			
			return salesRepository.save(sa);
		}
		else {
			return null;
		}
		
	}
	
	@DeleteMapping("{/id}")
	public String deleteById(@PathVariable Integer id) {
		
		salesRepository.deleteById(id);
		return "Sales Deleted by id " + id;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
