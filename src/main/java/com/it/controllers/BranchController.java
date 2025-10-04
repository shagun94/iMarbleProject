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

import com.it.entities.Branch;
import com.it.repository.BranchRepo;


@RestController
@RequestMapping("/branches")
public class BranchController {
	   @Autowired
	   private BranchRepo branchRepository;
	   
	   
	   @GetMapping
	   public List<Branch> getAllBranches()
	   {
		   return branchRepository.findAll();
	   }
	   
	   
	   @GetMapping("/{id}")
	   public Optional<Branch> getBranchbyId(@PathVariable Integer id)
	   {
		  return branchRepository.findById(id);
	   }
	   
	   //Add 
	   @PostMapping()
	   public Branch addBranch(@RequestBody Branch branch)
	   {
		   return branchRepository.save(branch);
	   }
	   
	   //Update 
	   @PutMapping("/{id}")
	   public Branch updateBranch(@RequestBody Branch branch,@PathVariable Integer id)
	   {
		   Optional<Branch> op = branchRepository.findById(id);
		   if(op.isPresent())
		   {
			   Branch br = op.get();
			   br.setName(branch.getName());
			   br.setAddress(branch.getAddress());
			   br.setMobile(branch.getMobile());
			   br.setStatus(branch.isStatus());
			   return branchRepository.save(br);
			   
		   }
		   else
		   {
			   return null;
		   }
	   }
	   
	   @DeleteMapping("/{id}")
	   public String deleteBranch(@PathVariable Integer id)
	   {
		  Optional<Branch> op = branchRepository.findById(id);
		  if(op.isPresent())
		  {
			  branchRepository.deleteById(id);
			  return "Branch is deleted and its id is " + id;
		  }
		  else
		  {
			  return "Branch Not Found";
		  }
	   }

}
