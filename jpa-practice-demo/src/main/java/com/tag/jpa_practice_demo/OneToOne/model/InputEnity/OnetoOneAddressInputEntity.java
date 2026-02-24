package com.tag.jpa_practice_demo.OneToOne.model.InputEnity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OnetoOneAddressInputEntity {
	
	private String line1;
	
	private String line2;
	
	private String pinCode;
	
	
}
