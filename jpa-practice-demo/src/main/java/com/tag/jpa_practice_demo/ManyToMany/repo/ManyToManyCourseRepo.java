package com.tag.jpa_practice_demo.ManyToMany.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tag.jpa_practice_demo.ManyToMany.model.DataEntity.ManyToManyDataEntityCourses;

public interface ManyToManyCourseRepo extends JpaRepository<ManyToManyDataEntityCourses, Long>{
	public ManyToManyDataEntityCourses findByCourseName(String name);
	
}
