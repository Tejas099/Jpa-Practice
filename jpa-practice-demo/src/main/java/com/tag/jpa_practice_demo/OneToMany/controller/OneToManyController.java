package com.tag.jpa_practice_demo.OneToMany.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tag.jpa_practice_demo.OneToMany.model.InputEntity.OneToManyInputEntityCart;
import com.tag.jpa_practice_demo.OneToMany.model.InputEntity.OneToManyInputEntityItem;
import com.tag.jpa_practice_demo.OneToMany.service.OneToManyService;

@RestController
@RequestMapping("/one-to-many")
public class OneToManyController {
	
	@Autowired
	OneToManyService oneToManyService;
	
	@PostMapping("/add-items")
	public String  addCartAndItems(@RequestBody OneToManyInputEntityCart cart) {
		//TODO: process POST request
		
		return oneToManyService.addCart(cart);
	}
	
	@PostMapping("/get-all-cart")
	public List<OneToManyInputEntityCart>  getAllCart() {
		//TODO: process POST request
		
		return oneToManyService.getAllCart();
	}
	
	@PostMapping("/add-item-to-cart")
	public String  addItemToCart(@RequestBody OneToManyInputEntityCart cart) {
		//TODO: process POST request
		
		return oneToManyService.addItemToCart(cart);
	}
	
	
	
	

}
