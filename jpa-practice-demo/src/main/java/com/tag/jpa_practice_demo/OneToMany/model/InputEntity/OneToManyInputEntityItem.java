package com.tag.jpa_practice_demo.OneToMany.model.InputEntity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OneToManyInputEntityItem {

	private String itemName;
	
	private String itemCategory;
	
	private int itemQuantity;
	
	
}
