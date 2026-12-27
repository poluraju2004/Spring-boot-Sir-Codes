package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
   private Integer id;
   private String firstName;
   private String lastName;
   private String city;
//   public Student(Integer id, String firstName, String lastName, String city) {
//	super();
//	this.id = id;
//	this.firstName = firstName;
//	this.lastName = lastName;
//	this.city = city;
//   }
//   public Student() {
//	super();
//	// TODO Auto-generated constructor stub
//   }
//   public Integer getId() {
//	return id;
//   }
//   public void setId(Integer id) {
//	this.id = id;
//   }
//   public String getFirstName() {
//	return firstName;
//   }
//   public void setFirstName(String firstName) {
//	this.firstName = firstName;
//   }
//   public String getLastName() {
//	return lastName;
//   }
//   public void setLastName(String lastName) {
//	this.lastName = lastName;
//   }
//   public String getCity() {
//	return city;
//   }
//   public void setCity(String city) {
//	this.city = city;
//   }
//   @Override
//   public String toString() {
//	return "Student [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", city=" + city + "]";
//   }
//   
	  
}
