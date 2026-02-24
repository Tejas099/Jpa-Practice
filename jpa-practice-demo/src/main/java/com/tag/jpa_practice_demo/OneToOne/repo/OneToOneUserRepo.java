package com.tag.jpa_practice_demo.OneToOne.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tag.jpa_practice_demo.OneToOne.model.DataEntity.OneToOneUserDataEntity;

public interface OneToOneUserRepo extends JpaRepository<OneToOneUserDataEntity, Long> {

	OneToOneUserDataEntity findByName(String userName);

}
