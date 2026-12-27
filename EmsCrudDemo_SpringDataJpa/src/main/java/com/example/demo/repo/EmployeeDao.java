package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Employee;
@Repository
public interface EmployeeDao extends JpaRepository<Employee,Integer> {
   // no need Impl
	// no need to write crud methods
	
	
	// find by place
	public List<Employee> findByPlace(String location);
	
	//find by firstname
	
	public List<Employee> findByFirstName(String firstname);

	public List<Employee> findByLastName(String lastName);
	
	
   public List<Employee>  findByLastNameOrderByFirstNameDesc(String lastname);
   
   public List<Employee>  findByLastNameOrderByFirstNameAsc(String lastname);
	
}
