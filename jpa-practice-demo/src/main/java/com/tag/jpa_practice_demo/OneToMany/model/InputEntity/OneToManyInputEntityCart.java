package com.tag.jpa_practice_demo.OneToMany.model.InputEntity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OneToManyInputEntityCart {
	
	private String cartName;
	
	private String cartCreationDate;
	
	private List<OneToManyInputEntityItem> items;

}
