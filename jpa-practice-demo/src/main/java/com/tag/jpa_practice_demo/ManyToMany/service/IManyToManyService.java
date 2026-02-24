package com.tag.jpa_practice_demo.ManyToMany.service;

import java.util.List;

import com.tag.jpa_practice_demo.ManyToMany.model.InputEntity.ManyToManyInputEntityCourses;
import com.tag.jpa_practice_demo.ManyToMany.model.InputEntity.ManyToManyInputEntityStudents;

public interface IManyToManyService {

	public String addCourses(List<ManyToManyInputEntityCourses> courses);
	public String addSingleCourses(ManyToManyInputEntityCourses course);
	public String addStudentsLikeCourses(ManyToManyInputEntityStudents students);
	
}
