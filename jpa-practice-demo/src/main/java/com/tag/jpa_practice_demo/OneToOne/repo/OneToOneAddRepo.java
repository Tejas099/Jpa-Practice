package com.tag.jpa_practice_demo.OneToOne.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tag.jpa_practice_demo.OneToOne.model.DataEntity.OneToOneAddressDataEntity;

public interface OneToOneAddRepo extends JpaRepository<OneToOneAddressDataEntity, Long>{
	

}
