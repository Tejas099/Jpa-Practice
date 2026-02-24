package com.tag.jpa_practice_demo.OneToMany.service;

import java.util.List;

import com.tag.jpa_practice_demo.OneToMany.model.InputEntity.OneToManyInputEntityCart;
import com.tag.jpa_practice_demo.OneToMany.model.InputEntity.OneToManyInputEntityItem;

public interface IOneToManyService {

	String addCart(OneToManyInputEntityCart cart);
	String addItemToCart(OneToManyInputEntityCart cart);
	List<OneToManyInputEntityCart> getAllCart();
}
