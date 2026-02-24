package com.tag.jpa_practice_demo.OneToOne.model.DataEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity(name = "ADDRESS")
public class OneToOneAddressDataEntity {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long add_id;
	
	private String line1;
	
	private String line2;
	
	private String pinCode;
	
	@OneToOne(mappedBy ="address", cascade = CascadeType.ALL)
//	@JoinColumn(name = "id", referencedColumnName = "id")
	private OneToOneUserDataEntity user;
	
	
}
