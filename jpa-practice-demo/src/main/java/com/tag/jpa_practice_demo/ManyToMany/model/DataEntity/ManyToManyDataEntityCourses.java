package com.tag.jpa_practice_demo.ManyToMany.model.DataEntity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity(name = "COURSES")
public class ManyToManyDataEntityCourses {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long courseId;
	
	private String courseName;
	
	@ManyToMany(mappedBy = "courses", cascade = CascadeType.ALL)
	private Set<ManyToManyDataEntityStudents> students;

}
