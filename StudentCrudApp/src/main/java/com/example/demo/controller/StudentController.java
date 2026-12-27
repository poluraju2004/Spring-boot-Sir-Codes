package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Student;
import com.example.demo.dto.ErrorResponse;
import com.example.demo.exception.StudentNotFoundException;

@RestController
@RequestMapping("/sms/api/v1")
public class StudentController {
	
	
	   @ExceptionHandler
	   public ResponseEntity<ErrorResponse> handleStudentException(StudentNotFoundException ex){
		   ErrorResponse err = new ErrorResponse();
		   err.setStatusCode(HttpStatus.NOT_FOUND.value());
		   err.setMessage(ex.getMessage());
		   err.setTimestamp(System.currentTimeMillis());
		   
		   return ResponseEntity.ok(err);
		   
	   }
		List<Student>  students = new ArrayList<>();

		public StudentController() {
			students.add(new Student(101,"MS","Dhoni","Ranchi"));
			students.add(new Student(102,"Ram","Charan","Hyd"));
			students.add(new Student(103,"Rahul","Krishna","Mumbai"));
		}
		
		// get all students
		@GetMapping("/students")
		public List<Student> getAllStudents(){
			return students;
		}
		
		// get Student By Id
		@GetMapping("/students/{studentId}")
		public ResponseEntity<?> getStudentById(@PathVariable Integer studentId) {
			if(studentId < 0 || studentId > 1000) {
				throw new StudentNotFoundException("Please Enter Valid ID");
			}
			for(Student s : students) {
				if(s.getId() == studentId) {
					return ResponseEntity.status(201).body(s);
				}
			}
			
			return ResponseEntity.status(404).body("Student with Id "+ studentId+ " not found");
		}
		
		
		
		//post student
		@PostMapping("/students")
		public String addStudent(@RequestBody Student theStudent) {
			students.add(theStudent);
			return "Student added Successfully";
		}
		
		
		
		// Update Student
		@PutMapping("/students/{id}")
		public Student updateStudent(@PathVariable Integer id, @RequestBody Student theStudent) {
			for(Student s : students) {
				if(s.getId() == id) {
					s.setFirstName(theStudent.getFirstName());
					s.setLastName(theStudent.getLastName());
					s.setCity(theStudent.getCity());
					return s;
				}
			}
			return null;
		}
		
		
		//delete student by id
//		@DeleteMapping("/students/{id}")
//		public String deleteMapping(@PathVariable Integer id) {
//			for(Student s : students) {
//				if(s.getId() == id) {
//					students.remove(s);
//					return "Student with id "+ id +" deleted Succesfully";
//				}
//			}
//			return "student with id "+ id +" not found in order to delete";
//		}
		@DeleteMapping("/students/{id}")
		public ResponseEntity<?> deleteMapping(@PathVariable Integer id) {
			Iterator<Student> itr = students.iterator();
			while(itr.hasNext()) {
				Student s = itr.next();
				if(s.getId() == id) {
					itr.remove();
					return ResponseEntity.status(201).body("Student with id "+ id +" deleted Succesfully");
				}
			}
			return ResponseEntity.status(404).body("student with id "+ id +" not found in order to delete");
		}
}
