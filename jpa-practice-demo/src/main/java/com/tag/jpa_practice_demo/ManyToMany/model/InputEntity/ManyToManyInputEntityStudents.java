package com.tag.jpa_practice_demo.ManyToMany.model.InputEntity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManyToManyInputEntityStudents {
	
	private String name;
	
	private List<ManyToManyInputEntityCourses> courses;

}
