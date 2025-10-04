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
import com.it.repository.BrandRepo;

@RestController
@RequestMapping("/Brands")
public class BrandController {
	@Autowired
	  private BrandRepo brandRepository;
	  
	  //Get 
	  @GetMapping()
	  public List<Brand> getAllBrandss()
	  {
		  return brandRepository.findAll();
	  }
	  
	  //Get Brand By Id
	  @GetMapping("/{id}")
	  public Optional<Brand> getBrandById(@PathVariable Integer id)
	  {
		  return brandRepository.findById(id);
	  }
	  
	  //Add Brand
	  @PostMapping()
	  public Brand addBrand(@RequestBody Brand brand)
	  { 
		return brandRepository.save(brand);  
	  }
	  
	  //Update Brand
	  @PutMapping("/{id}")
	  public Brand updateBrand(@RequestBody Brand brand, @PathVariable Integer id)
	  {
		  Optional<Brand> op = brandRepository.findById(id);
		  if(op.isPresent())
		  {
			  Brand bl = op.get();
			  bl.setTitle(brand.getTitle());
			  bl.setImage(brand.getImage());
			  bl.setStatus(brand.isStatus());
			  return brandRepository.save(bl);
		  }
		  else
		  {
			  return null;
		  }
	  }
	  
	  //Delete Brand
	  @DeleteMapping("/{id}")
	  public String deleteClient(@PathVariable Integer id)
	  {
		  Optional<Brand> op = brandRepository.findById(id);
		  if(op.isPresent())
		  {
			  brandRepository.deleteById(id);
			  return "Brand deleted and its Brand id is " + id;
		  }
		  else
		  {
			  return "Brand Not Found";
		  }
	  }


}
