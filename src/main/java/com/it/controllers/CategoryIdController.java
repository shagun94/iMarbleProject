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

import com.it.entities.Brand;
import com.it.entities.CategoryId;
import com.it.repository.BrandRepo;
import com.it.repository.CategoryIdRepo;

@RestController
@RequestMapping("/CategoryId")
public class CategoryIdController {
	
	@Autowired
	  private CategoryIdRepo categoryIdRepository;
	  
	  //Get 
	  @GetMapping()
	  public List<CategoryId> getAllCategoryId()
	  {
		  return categoryIdRepository.findAll();
	  }
	  
	  //Get 
	  @GetMapping("/{id}")
	  public Optional<CategoryId> getCategoryIdById(@PathVariable Integer id)
	  {
		  return categoryIdRepository.findById(id);
	  }
	  
	  //Add 
	  @PostMapping()
	  public CategoryId addCategoryId(@RequestBody CategoryId categoryId)
	  { 
		return categoryIdRepository.save(categoryId);  
	  }
	  
	  //Update 
	  @PutMapping("/{id}")
	  public CategoryId updateCategoryId(@RequestBody CategoryId categoryId, @PathVariable Integer id)
	  {
		  Optional<CategoryId> op = categoryIdRepository.findById(id);
		  if(op.isPresent())
		  {
			  CategoryId cl = op.get();
			  cl.setTitle(categoryId.getTitle());
			  cl.setImage(categoryId.getImage());
			  cl.setStatus(categoryId.isStatus());
			  cl.setDescription(categoryId.getDescription());
			  return categoryIdRepository.save(cl);
		  }
		  else
		  {
			  return null;
		  }
	  }
	  
	  //Delete 
	  @DeleteMapping("/{id}")
	  public String deleteCategoryId(@PathVariable Integer id)
	  {
		  Optional<CategoryId> op = categoryIdRepository.findById(id);
		  if(op.isPresent())
		  {
			  categoryIdRepository.deleteById(id);
			  return "CategoryId deleted and its CategoryId id is " + id;
		  }
		  else
		  {
			  return "CategoryId Not Found";
		  }
	  }


}
