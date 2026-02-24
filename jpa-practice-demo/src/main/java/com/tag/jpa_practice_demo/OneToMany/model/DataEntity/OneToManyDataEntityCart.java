package com.tag.jpa_practice_demo.OneToMany.model.DataEntity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity(name = "CARTS")
public class OneToManyDataEntityCart {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cartId;

	private String cartName;
	
	private String cartCreationDate;
	
	@OneToMany(mappedBy = "cart",cascade = CascadeType.ALL)
	private List<OneToManyDataEntityItem> items;

}
