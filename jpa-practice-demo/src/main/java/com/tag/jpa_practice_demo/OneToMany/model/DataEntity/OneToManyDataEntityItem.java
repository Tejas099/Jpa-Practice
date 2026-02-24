package com.tag.jpa_practice_demo.OneToMany.model.DataEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity(name = "ITEMS")
public class OneToManyDataEntityItem {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long itemId;
	
	private String itemName;
	
	private String itemCategory;
	
	private int itemQuantity;
	
	
	@ManyToOne
	@JoinColumn()
	private OneToManyDataEntityCart cart;
	

}
