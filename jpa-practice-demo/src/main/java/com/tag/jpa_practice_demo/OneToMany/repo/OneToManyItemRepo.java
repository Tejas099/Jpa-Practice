package com.tag.jpa_practice_demo.OneToMany.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tag.jpa_practice_demo.OneToMany.model.DataEntity.OneToManyDataEntityItem;

public interface OneToManyItemRepo extends JpaRepository<OneToManyDataEntityItem, Long>{

}
