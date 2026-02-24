package com.tag.jpa_practice_demo.ManyToMany.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tag.jpa_practice_demo.ManyToMany.model.DataEntity.ManyToManyDataEntityCourses;
import com.tag.jpa_practice_demo.ManyToMany.model.DataEntity.ManyToManyDataEntityStudents;
import com.tag.jpa_practice_demo.ManyToMany.model.InputEntity.ManyToManyInputEntityCourses;
import com.tag.jpa_practice_demo.ManyToMany.model.InputEntity.ManyToManyInputEntityStudents;
import com.tag.jpa_practice_demo.ManyToMany.repo.ManyToManyCourseRepo;
import com.tag.jpa_practice_demo.ManyToMany.repo.ManyToManyStudendRepo;

@Service
public class ManyToManyService implements IManyToManyService{
	
	@Autowired
	ManyToManyCourseRepo courseRepo;
	
	@Autowired
	ManyToManyStudendRepo studentRepo;

	
	///Method is call from this endpoint -> (/add-all-courses)
	@Override
	public String addCourses(List<ManyToManyInputEntityCourses> courses) {
		// TODO Auto-generated method stub
		
		//saveAllCoursesInDB(courses);
		
		for (ManyToManyInputEntityCourses course : courses) {
			if(courseRepo.findByCourseName(course.getName()) == null) {
				ManyToManyDataEntityCourses dataCourse = new ManyToManyDataEntityCourses();
				dataCourse.setCourseName(course.getName());
				
				courseRepo.save(dataCourse);
			}
		}
		
		return "Course List Saved Successfull";
	}

	///Method is call from this endpoint -> (/add-a-courses)
	@Override
	public String addSingleCourses(ManyToManyInputEntityCourses course) {
		// TODO Auto-generated method stub
		
		if(courseRepo.findByCourseName(course.getName()) == null) {
			ManyToManyDataEntityCourses dataCourse = new ManyToManyDataEntityCourses();
			dataCourse.setCourseName(course.getName());
			
			courseRepo.save(dataCourse);
			return "Course Saved Successfully";
		} else {
			return "Course Already Exists";
		}
		
	}

	///Method is call from this endpoint -> /add-student")
	@Override
	public String addStudentsLikeCourses(ManyToManyInputEntityStudents students) {
		// TODO Auto-generated method stub
		
		if(studentRepo.findByName(students.getName()) == null) {
			
			//Add Object through Student Entity
			ManyToManyDataEntityStudents student = new ManyToManyDataEntityStudents();
			
			student.setName(students.getName());
			student.setCourses(transformInputCourseListToDataCourseListUniqueListNotinDB(students.getCourses()));
			
			studentRepo.save(student);
			
			return "Student Added Success Fully";
			
			
			
		} else {
			//Here in Course Object -> Students reference is not present;
//			addCourses(students.getCourses());
		}
		
		return "Some Thing went Wrong";
	}
	
	
	
	///Method is call from this endpoint -> /get-all-student")
	public List<ManyToManyInputEntityStudents> getAllStudents(){
		
		List<ManyToManyDataEntityStudents> dataStudentsList = studentRepo.findAll();
		
		List<ManyToManyInputEntityStudents> studentsList = new ArrayList<>() ;
		
		if(dataStudentsList != null || !dataStudentsList.isEmpty()) {
			return transformDataStudentListToInputStudentList(dataStudentsList);
		} else {
			return studentsList;
		}
		
	}
	
	
	///Method is call from this endpoint -> /get-all-courses")
	public List<ManyToManyInputEntityCourses> getAllCourses() {
		
		List<ManyToManyDataEntityCourses> dataCourseList = courseRepo.findAll();
		
		List<ManyToManyInputEntityCourses> courseList = new ArrayList<>() ;
		
		if(dataCourseList == null || !dataCourseList.isEmpty()) {
			return transformDataCourseListToInputCourseList(dataCourseList);
		}else {
			return courseList;
		}
	}
	
	
	
	//*********************************************************************
	///Generic Method implementation Below
	

	public Boolean saveAllCoursesInDB(List<ManyToManyInputEntityCourses> courses) {
		for (ManyToManyInputEntityCourses course : courses) {
			if(courseRepo.findByCourseName(course.getName()) == null) {
				ManyToManyDataEntityCourses dataCourse = new ManyToManyDataEntityCourses();
				dataCourse.setCourseName(course.getName());
				
				courseRepo.save(dataCourse);
			}
		}
		return true;
	}
	
	public Set<ManyToManyDataEntityCourses> transformInputCourseListToDataCourseListUniqueListNotinDB(List<ManyToManyInputEntityCourses> courses) {
		
//		List<ManyToManyDataEntityCourses> dataCoursesList = new ArrayList<>();
		 
		Set<ManyToManyDataEntityCourses> dataCourseSet = new HashSet<>();
		for (ManyToManyInputEntityCourses course : courses) {
			if(courseRepo.findByCourseName(course.getName()) == null) {
				ManyToManyDataEntityCourses dataCourse = new ManyToManyDataEntityCourses();
				dataCourse.setCourseName(course.getName());
				dataCourseSet.add(dataCourse);
//				courseRepo.save(dataCourse);
			}
		}
		return dataCourseSet;
	}
	
	public Set<ManyToManyDataEntityCourses> transformInputCourseListToDataCourseList(
			List<ManyToManyInputEntityCourses> courses) {


		Set<ManyToManyDataEntityCourses> dataCourseSet = new HashSet<>();
		for (ManyToManyInputEntityCourses course : courses) {
			ManyToManyDataEntityCourses dataCourse = new ManyToManyDataEntityCourses();
			dataCourse.setCourseName(course.getName());
			dataCourseSet.add(dataCourse);
//			courseRepo.save(dataCourse);
		}
		return dataCourseSet;
	}

	
    public List<ManyToManyInputEntityCourses> transformDataCourseListToInputCourseList(Collection<ManyToManyDataEntityCourses> set) {
		
//		List<ManyToManyDataEntityCourses> dataCoursesList = new ArrayList<>();
		 
		List<ManyToManyInputEntityCourses> courseList = new ArrayList<>();
		for (ManyToManyDataEntityCourses course : set) {
			ManyToManyInputEntityCourses inputCourse = new ManyToManyInputEntityCourses();
			inputCourse.setName(course.getCourseName());
			courseList.add(inputCourse);
//			courseRepo.save(dataCourse);

		}
		return courseList;
	}
    
    
	public List<ManyToManyInputEntityStudents> transformDataStudentListToInputStudentList(
			List<ManyToManyDataEntityStudents> dataStudents) {

		List<ManyToManyInputEntityStudents> studentsList = new ArrayList<>();
		for (ManyToManyDataEntityStudents students : dataStudents) {
			ManyToManyInputEntityStudents inputStudents = new ManyToManyInputEntityStudents();
			inputStudents.setName(students.getName());
			if (!students.getCourses().isEmpty()) {
				inputStudents.setCourses(transformDataCourseListToInputCourseList(students.getCourses()));
			}

			studentsList.add(inputStudents);
//			courseRepo.save(dataCourse);

		}
		return studentsList;
	}
	

}
