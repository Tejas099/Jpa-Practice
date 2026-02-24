package com.tag.jpa_practice_demo.OneToOne.model.InputEnity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OneToOneUserInputEntity {
	
	private String name;
	
	private String email;
	
	private String age;
	
	private OnetoOneAddressInputEntity address;
}
