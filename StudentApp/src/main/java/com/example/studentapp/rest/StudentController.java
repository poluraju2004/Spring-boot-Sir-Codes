package com.example.studentapp.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PostExchange;

import com.example.studentapp.model.Student;

@RestController
@RequestMapping("/sms/api/v1")
public class StudentController {
	
	private List<Student> studList = new ArrayList();
	
	@GetMapping("/students")
	public List<Student> getAllStudents(){
		studList.forEach(System.out::println);
		return studList; // JSON Array
	}

	@GetMapping("/students/{id}")
	public Student getStudentById(@PathVariable("id") int studId) {
		for(Student std : studList) {
			if(std.getSid() == studId)
				return std; // JSON object
		}
		
		return null; // JSON object
	}
	
	@PostMapping("/students")
	public Student addStudent(@RequestBody  Student stud) {
		studList.add(stud);
		return stud; // JSON object
	}
	
	@DeleteMapping("/students/{id}")
	public String deleteById(@PathVariable("id") int studId) {
		for(Student std : studList) {
			if(std.getSid() == studId)
				studList.remove(std);
			return "Student with sid "+studId+" deleted!";
		}
		return "";
	}
}
