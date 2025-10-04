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

import com.it.entities.MissingItem;
import com.it.repository.MissingItemRepo;


@RestController
@RequestMapping("/missingItem")
	
public class MissingItemController {

	  @Autowired
	  private MissingItemRepo missingItemRepository;
	  
	  //Get 
	  @GetMapping()
	  public List<MissingItem> getAllMissingItem()
	  {
		  return missingItemRepository.findAll();
	  }
	  
	  
	  @GetMapping("/{id}")
	  public Optional<MissingItem> getMissingItemById(@PathVariable Integer id)
	  {
		  return missingItemRepository.findById(id);
	  }
	  
	  //Add 
	  @PostMapping()
	  public MissingItem addMissingItem(@RequestBody MissingItem MissingItem)
	  { 
		return missingItemRepository.save(MissingItem);  
	  }
	  
	  //Update 
	  @PutMapping("/{id}")
	  public MissingItem updateMissingItem(@RequestBody MissingItem MissingItem, @PathVariable Integer id)
	  {
		  Optional<MissingItem> op = missingItemRepository.findById(id);
		  if(op.isPresent())
		  {
			  MissingItem mi = op.get();
			  mi.setDiscription(MissingItem.getDiscription());
			  mi.setProductid(MissingItem.getProductid());
			  mi.setQuantity(MissingItem.getQuantity());
			  mi.setMissingType(MissingItem.getMissingType());
			  return missingItemRepository.save(mi);
		  }
		  else
		  {
			  return null;
		  }
	  }
	  
	  
	  @DeleteMapping("/{id}")
	  public String deleteMissingItem(@PathVariable Integer id)
	  {
		  Optional<MissingItem> op = missingItemRepository.findById(id);
		  if(op.isPresent())
		  {
			  missingItemRepository.deleteById(id);
			  return "MissingItem deleted and its MissingItem id is " + id;
		  }
		  else
		  {
			  return "MissingItem Not Found";
		  }
	  }


}
