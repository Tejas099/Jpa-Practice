package com.tag.jpa_practice_demo.OneToMany.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tag.jpa_practice_demo.OneToMany.model.DataEntity.OneToManyDataEntityCart;

public interface OneToManyCartRepo extends JpaRepository<OneToManyDataEntityCart, Long>{
	public OneToManyDataEntityCart findByCartName(String cartName);

	
}
