package com.tag.jpa_practice_demo.ManyToMany.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tag.jpa_practice_demo.ManyToMany.model.InputEntity.ManyToManyInputEntityCourses;
import com.tag.jpa_practice_demo.ManyToMany.model.InputEntity.ManyToManyInputEntityStudents;
import com.tag.jpa_practice_demo.ManyToMany.service.ManyToManyService;

@RestController
@RequestMapping("/many-to-many")
public class ManyToManyController {
	
	@Autowired
	ManyToManyService service;
	
	//
	@PostMapping("/add-all-courses")
	public String addCourses(@RequestBody List<ManyToManyInputEntityCourses> courses) {
		
		return service.addCourses(courses);
	}
	
	
	@PostMapping("/add-a-courses")
	public String addSingleCourses(@RequestBody ManyToManyInputEntityCourses course) {
		
		return service.addSingleCourses(course);
//		List<ManyToManyInputEntityCourses>  courses= new ArrayList<>();
//		courses.add(course);
//		return service.addCourses(courses);
		
	}
	
	
	@PostMapping("/add-student")
	public String addStudents(@RequestBody ManyToManyInputEntityStudents students) {
		
		return service.addStudentsLikeCourses(students);
	}
	
	
	@PostMapping("/get-all-student")
	public List<ManyToManyInputEntityStudents>  getAllStudents() {
		
		return service.getAllStudents();
	}
	
	@PostMapping("/get-all-courses")
	public List<ManyToManyInputEntityCourses> getAllCourses() {
		
		return service.getAllCourses();
	}
	

}
