package com.tag.jpa_practice_demo.OneToOne.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tag.jpa_practice_demo.JpaPracticeDemoApplication;
import com.tag.jpa_practice_demo.OneToOne.model.InputEnity.OneToOneUserInputEntity;
import com.tag.jpa_practice_demo.OneToOne.service.OneToOneUserService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/one-to-one")
public class OneToOneController {
	
	@Autowired
	OneToOneUserService userService;
	
	@PostMapping("/add-user")
	public String addUser(@RequestBody OneToOneUserInputEntity user) {
		log.debug("sksmks");
		return userService.addUser(user);
	}
	
	
	@PostMapping("/get-all-users")
	public List<OneToOneUserInputEntity> getAllUsers() {
		return userService.getAllUsers();
	}
	

	@PostMapping("/add-address")
	public String addAddress(@RequestBody OneToOneUserInputEntity user) {
		log.debug("sksmks");
		return userService.addAdress(user);
	}
	
	

}
