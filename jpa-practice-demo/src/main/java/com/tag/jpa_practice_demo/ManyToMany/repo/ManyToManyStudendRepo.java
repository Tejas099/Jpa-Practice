package com.tag.jpa_practice_demo.ManyToMany.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tag.jpa_practice_demo.ManyToMany.model.DataEntity.ManyToManyDataEntityStudents;

public interface ManyToManyStudendRepo extends JpaRepository<ManyToManyDataEntityStudents, Long> {
	ManyToManyDataEntityStudents findByName(String name);
}
