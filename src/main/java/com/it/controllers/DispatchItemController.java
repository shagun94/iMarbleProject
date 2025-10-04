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

import com.it.entities.DispatchItems;
import com.it.repository.DispatchItemsRepo;

@RestController
@RequestMapping("/dispatchItem")
public class DispatchItemController {
	
	  @Autowired
	  private DispatchItemsRepo dispatchItemsRepository;
	  
	  //Get All DispatchItems
	  @GetMapping()
	  public List<DispatchItems> getAllDispatchItem()
	  {
		  return dispatchItemsRepository.findAll();
	  }
	  
	  
	  @GetMapping("/{id}")
	  public Optional<DispatchItems> getDispatchItemsById(@PathVariable Integer id)
	  {
		  return dispatchItemsRepository.findById(id);
	  }
	  
	  //Add Client
	  @PostMapping()
	  public DispatchItems addDispatchItems(@RequestBody DispatchItems dispatchItems)
	  { 
		return dispatchItemsRepository.save(dispatchItems);  
	  }
	  
	  //Update 
	  @PutMapping("/{id}")
	  public DispatchItems updateDispatchItems(@RequestBody DispatchItems dispatchItems, @PathVariable Integer id)
	  {
		  Optional<DispatchItems> op = dispatchItemsRepository.findById(id);
		  if(op.isPresent())
		  {
			  DispatchItems di = op.get();
			  di.setDispatchid(dispatchItems.getDispatchid());
			  di.setSalesid(dispatchItems.getSalesid());
			  di.setQuantity(dispatchItems.getQuantity());
			  return dispatchItemsRepository.save(di);
		  }
		  else
		  {
			  return null;
		  }
	  }
	  
	  
	  @DeleteMapping("/{id}")
	  public String deleteDispatchItems(@PathVariable Integer id)
	  {
		  Optional<DispatchItems> op = dispatchItemsRepository.findById(id);
		  if(op.isPresent())
		  {
			  dispatchItemsRepository.deleteById(id);
			  return "DispatchItems deleted and its DispatchItems id is " + id;
		  }
		  else
		  {
			  return "DispatchItems Not Found";
		  }
	  }

}
