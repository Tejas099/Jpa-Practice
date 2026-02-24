package com.tag.jpa_practice_demo.OneToOne.service;

import java.util.List;

import com.tag.jpa_practice_demo.OneToOne.model.InputEnity.OneToOneUserInputEntity;

public interface IOneToOneUserService {

	public String addUser(OneToOneUserInputEntity user);
	public OneToOneUserInputEntity getUserById();
	public List<OneToOneUserInputEntity> getAllUsers();
	
}
