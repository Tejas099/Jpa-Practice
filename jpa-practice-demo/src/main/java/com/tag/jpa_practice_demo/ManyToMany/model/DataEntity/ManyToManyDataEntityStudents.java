package com.tag.jpa_practice_demo.ManyToMany.model.DataEntity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity(name = "STUDENTS")
public class ManyToManyDataEntityStudents {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name ="STUDENT_LIKES", 
	joinColumns = @JoinColumn(referencedColumnName = "id"), 
	inverseJoinColumns = @JoinColumn(referencedColumnName = "courseId"))
	private Set<ManyToManyDataEntityCourses> courses;
}
