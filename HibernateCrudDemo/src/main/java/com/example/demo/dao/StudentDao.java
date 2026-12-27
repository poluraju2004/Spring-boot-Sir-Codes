package com.example.demo.dao;

import java.util.List;

import com.example.demo.entity.Student;

public interface StudentDao  {
	//add student
	public void save(Student theStudent);
	
	
	// find by id
	public Student findById(Integer id);
	
	//find all students
	public List<Student> findAll();
	
	//find student by lastname
	public List<Student> findByLastName(String theLastName);
	
	//update student by id
	public void updateStudentById(Integer id);
	
	
	//DELETE BY ID
	public void deleteStudentById(Integer id);
}
