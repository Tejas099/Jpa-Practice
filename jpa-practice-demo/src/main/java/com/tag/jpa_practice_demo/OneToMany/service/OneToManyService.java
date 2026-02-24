package com.tag.jpa_practice_demo.OneToMany.service;

import java.awt.print.Printable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tag.jpa_practice_demo.OneToMany.model.DataEntity.OneToManyDataEntityCart;
import com.tag.jpa_practice_demo.OneToMany.model.DataEntity.OneToManyDataEntityItem;
import com.tag.jpa_practice_demo.OneToMany.model.InputEntity.OneToManyInputEntityCart;
import com.tag.jpa_practice_demo.OneToMany.model.InputEntity.OneToManyInputEntityItem;
import com.tag.jpa_practice_demo.OneToMany.repo.OneToManyCartRepo;
import com.tag.jpa_practice_demo.OneToMany.repo.OneToManyItemRepo;

@Service
public class OneToManyService implements IOneToManyService {

	@Autowired
	OneToManyCartRepo cartRepo;
	
	@Autowired
	OneToManyItemRepo itemRepo;
	
	
	@Override
	public String addCart(OneToManyInputEntityCart cart) {
		// TODO Auto-generated method stub
		
		OneToManyDataEntityCart dataCart = new OneToManyDataEntityCart();
		dataCart.setCartName(cart.getCartName());
		dataCart.setCartCreationDate(LocalDate.now().toString());
//		dataCart.setItems(new ArrayList<>());
		
//		cartRepo.saveAndFlush(dataCart);
		
//		OneToManyDataEntityCart cartRef = cartRepo.findByCartName(cart.getCartName());
//		
//		System.out.println(cartRef);
		
		//Creating set;
		
		
		

		
		//List
//		cartRef.setItems(dataItems);
//		cartRepo.save(cartRef);
		
//		dataCart.setItems(dataItems);
//		OneToManyDataEntityCart savedCart =	cartRepo.save(dataCart);
//		System.out.println(savedCart);
		
		List<OneToManyDataEntityItem> dataItemList = new ArrayList<>();
			
		
		for(OneToManyInputEntityItem item: cart.getItems()) {
			
			OneToManyDataEntityItem dataItem = new OneToManyDataEntityItem();
			dataItem.setItemName(item.getItemName());
			dataItem.setItemCategory(item.getItemCategory());
			dataItem.setItemQuantity(item.getItemQuantity());
			//dataItem.setCart(dataCart);
			
			dataItemList.add(dataItem);
			
			
		}
		dataCart.setItems(dataItemList);
		cartRepo.save(dataCart);
		
//		addItems(cart.getCartName(),cart.getItems());
		
		
		return "Cart added Successfully";
	}
	
	public void addItems(String name, List<OneToManyInputEntityItem> cart ) {
		
		OneToManyDataEntityCart dataCart =null;
		dataCart = cartRepo.findByCartName(name);
		
		
		List<OneToManyDataEntityItem> dataItemList = new ArrayList<>();
			
		
		for(OneToManyInputEntityItem item: cart) {
			
			OneToManyDataEntityItem dataItem = new OneToManyDataEntityItem();
			dataItem.setItemName(item.getItemName());
			dataItem.setItemCategory(item.getItemCategory());
			dataItem.setItemQuantity(item.getItemQuantity());
//			dataItem.setCart(dataCart);
			
			dataItemList.add(dataItem);
			
			
		}
		dataCart.setItems(dataItemList);
		
		cartRepo.save(dataCart);
		
	}

	@Override
	public String addItemToCart(OneToManyInputEntityCart cart) {
		// TODO Auto-generated method stub
		
//		OneToManyDataEntityItem dataItem = new OneToManyDataEntityItem();
//		dataItem.setItemName(item.getItemName());
//		dataItem.setItemCategory(item.getItemCategory());
//		dataItem.setItemQuantity(item.getItemQuantity());
//		
//		itemRepo.save(dataItem);
		
//		OneToManyDataEntityCart dataCart = new OneToManyDataEntityCart();
//		dataCart.setCartName(cart.getCartName());
//		dataCart.setCartCreationDate(LocalDate.now().toString());
		
//		cartRepo.saveAndFlush(dataCart);
		
		OneToManyDataEntityCart cartRef = null;
		cartRef = cartRepo.findByCartName(cart.getCartName());
		
		
		if(cartRef == null) {
			cartRef = new OneToManyDataEntityCart();
			cartRef.setCartName(cart.getCartName());
			cartRef.setCartCreationDate(LocalDate.now().toString());
		}
		
		System.out.println(cartRef);
		
		//Creating set;
		List<OneToManyDataEntityItem> dataItems = new ArrayList<>();
		
		for(OneToManyInputEntityItem item: cart.getItems()) {
			
			OneToManyDataEntityItem dataItem = new OneToManyDataEntityItem();
			dataItem.setItemName(item.getItemName());
			dataItem.setItemCategory(item.getItemCategory());
			dataItem.setItemQuantity(item.getItemQuantity());
			dataItem.setCart(cartRef);
			itemRepo.save(dataItem);
			
			dataItems.add(dataItem);
			
		}
		
		//List
		cartRef.setItems(dataItems);
//		cartRepo.save(cartRef);
//		itemRepo.saveAll(dataItems);
		
		return "Item added Successfully";
	}

	@Override
	public List<OneToManyInputEntityCart> getAllCart() {
		// TODO Auto-generated method stub
		
		List<OneToManyDataEntityCart> dataCarts = cartRepo.findAll();
		
		List<OneToManyInputEntityCart> carts = new ArrayList<>();
		
		for(OneToManyDataEntityCart dataCart: dataCarts) {
			OneToManyInputEntityCart outputCart = new OneToManyInputEntityCart();
			
			List<OneToManyInputEntityItem> ouputItemsList = new ArrayList<>();
			
			outputCart.setCartName(dataCart.getCartName());
			outputCart.setCartCreationDate(dataCart.getCartCreationDate());
			
			for(OneToManyDataEntityItem outputItem : dataCart.getItems()) {
				
				OneToManyInputEntityItem outputItemm = new OneToManyInputEntityItem();
				
				outputItemm.setItemName(outputItem.getItemName());
				outputItemm.setItemCategory(outputItem.getItemCategory());
				outputItemm.setItemQuantity(outputItem.getItemQuantity());
				
				ouputItemsList.add(outputItemm);
			}
			
			outputCart.setItems(ouputItemsList);
			
			carts.add(outputCart);
		}
		
		
		return carts;
	}

}
