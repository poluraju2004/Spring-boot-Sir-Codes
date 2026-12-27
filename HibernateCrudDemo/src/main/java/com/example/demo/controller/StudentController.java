package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.StudentDao;
import com.example.demo.entity.Student;

@RestController
@RequestMapping("/api")
public class StudentController {
	
	private StudentDao theStudentDao;
	public  StudentController(StudentDao theStudentDao ) {
		this.theStudentDao = theStudentDao;
	}

	
	@PostMapping("/students")
	public String addStudent(@RequestBody Student s) {
		theStudentDao.save(s);
		return "student added succesfully";
	}
	
	@GetMapping("/students/{id}")
	public Student getStudentById(@PathVariable Integer id) {
		Student s = theStudentDao.findById(id);
		return s;
	}
	
	
	@GetMapping("/students")
	public List<Student> getAll(){
		return theStudentDao.findAll();
	}
	@GetMapping("/students/lastName/{lastname}")
	public List<Student> getStudentByLastName(@PathVariable String lastname){
		return theStudentDao.findByLastName(lastname);
	}
	
	@PutMapping("/students/{id}")
	public String updateStudentById(@PathVariable Integer id) {
		theStudentDao.updateStudentById(id);
		return "student updated suceessfully";
	}
	
	@DeleteMapping("/students/{id}")
	public String deleteStudentById(@PathVariable Integer id) {
		theStudentDao.deleteStudentById(id);
		return " deleted succesfully";
	}
}
