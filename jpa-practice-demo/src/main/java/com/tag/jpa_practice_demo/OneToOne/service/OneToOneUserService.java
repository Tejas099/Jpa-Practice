package com.tag.jpa_practice_demo.OneToOne.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tag.jpa_practice_demo.OneToOne.controller.OneToOneController;
import com.tag.jpa_practice_demo.OneToOne.model.DataEntity.OneToOneAddressDataEntity;
import com.tag.jpa_practice_demo.OneToOne.model.DataEntity.OneToOneUserDataEntity;
import com.tag.jpa_practice_demo.OneToOne.model.InputEnity.OneToOneUserInputEntity;
import com.tag.jpa_practice_demo.OneToOne.model.InputEnity.OnetoOneAddressInputEntity;
import com.tag.jpa_practice_demo.OneToOne.repo.OneToOneAddRepo;
import com.tag.jpa_practice_demo.OneToOne.repo.OneToOneUserRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class OneToOneUserService implements IOneToOneUserService{

	@Autowired
	OneToOneUserRepo userRepo;
	
	@Autowired
	OneToOneAddRepo addRepo;
	
	@Override
	public String addUser(OneToOneUserInputEntity user) {
		// TODO Auto-generated method stub
		OneToOneUserDataEntity DataUser = new OneToOneUserDataEntity();
		
		DataUser.setName(user.getName());
		DataUser.setEmail(user.getEmail());
		DataUser.setAge(user.getAge());
		
		
//		OneToOneAddressDataEntity  dataUserAdd = new OneToOneAddressDataEntity();
//		dataUserAdd.setLine1(user.getAddress().getLine1());
//		dataUserAdd.setLine2(user.getAddress().getLine2());
//		dataUserAdd.setPinCode(user.getAddress().getPinCode());
//		dataUserAdd.setUser(DataUser);
//		DataUser.setAddress(dataUserAdd);
		
		
		userRepo.save(DataUser);
		return "User Added Successfully";
	}
	
	public String addAdress(OneToOneUserInputEntity user) {
		
		
		OneToOneUserDataEntity dataUser  = null;
		dataUser = userRepo.findByName(user.getName());
		
		if(dataUser == null) {
			dataUser = new OneToOneUserDataEntity();
			dataUser.setName(user.getName());
			dataUser.setEmail(user.getEmail());
			dataUser.setAge(user.getAge());
		}
		
		OneToOneAddressDataEntity  dataUserAdd = new OneToOneAddressDataEntity();
		dataUserAdd.setLine1(user.getAddress().getLine1());
		dataUserAdd.setLine2(user.getAddress().getLine2());
		dataUserAdd.setPinCode(user.getAddress().getPinCode());
		
		log.debug("DATA : " +dataUser);
		log.debug("DATA ADD: " +dataUserAdd);
		dataUser.setAddress(dataUserAdd);
		log.debug("DATA AF: "+ dataUser);
		log.debug("DATA ADD AF: " +dataUserAdd);
		
		dataUserAdd.setUser(dataUser);
		
		
		
		
//		userRepo.save(dataUser);
		addRepo.save(dataUserAdd);
	
		
		return "saved";
		
	}

	@Override
	public OneToOneUserInputEntity getUserById() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<OneToOneUserInputEntity> getAllUsers() {
		// TODO Auto-generated method stub
		List<OneToOneUserDataEntity> dataAllusers = userRepo.findAll();
		
		List<OneToOneUserInputEntity> allUsers  = new ArrayList<>();
		
		for (OneToOneUserDataEntity dataUser : dataAllusers) {
			OneToOneUserInputEntity user = new OneToOneUserInputEntity();
			user.setName(dataUser.getName());
			user.setEmail(dataUser.getEmail());
			user.setAge(dataUser.getAge());
			
			
			if(dataUser.getAddress() != null) {
				OnetoOneAddressInputEntity address = new OnetoOneAddressInputEntity();
				address.setLine1(dataUser.getAddress().getLine1());
				address.setLine2(dataUser.getAddress().getLine2());
				address.setPinCode(dataUser.getAddress().getPinCode());
				
				user.setAddress(address);
			}
			
			//Adding User to list
			allUsers.add(user);
			
			
		}
		
		return allUsers;
	}

}
