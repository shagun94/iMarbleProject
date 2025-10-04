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

import com.it.entities.User;
import com.it.repository.UserRepo;


@RestController
@RequestMapping("/users")
public class UserController {
	   @Autowired
	   private UserRepo userRepository;
	   
	   //Get All Staff
	   @GetMapping
	   public List<User> getAllUsers()
	   {
		   return userRepository.findAll();
	   }
	   
	   //Get Staff By Id
	   @GetMapping("/{id}")
	   public Optional<User> getUserbyId(@PathVariable Integer id)
	   {
		  return userRepository.findById(id);
	   }
	   
	   //Add Staff
	   @PostMapping()
	   public User addUser(@RequestBody User user)
	   {
		   return userRepository.save(user);
	   }
	   
	   //Update Staff
	   @PutMapping("/{id}")
	   public User updateUser(@RequestBody User user,@PathVariable Integer id)
	   {
		   Optional<User> op = userRepository.findById(id);
		   if(op.isPresent())
		   {
			   User us = op.get();
			   us.setName(user.getName());
			   us.setPassword(user.getPassword());
			   us.setMobile(user.getMobile());
			   us.setStatus(user.isStatus());
			   us.setRole(user.getRole());
			   return userRepository.save(us);
			   
		   }
		   else
		   {
			   return null;
		   }
	   }
	   
	   @DeleteMapping("/{id}")
	   public String deleteUser(@PathVariable Integer id)
	   {
		  Optional<User> op = userRepository.findById(id);
		  if(op.isPresent())
		  {
			  userRepository.deleteById(id);
			  return "User is deleted and its id is " + id;
		  }
		  else
		  {
			  return "User Not Found";
		  }
	   }

}



