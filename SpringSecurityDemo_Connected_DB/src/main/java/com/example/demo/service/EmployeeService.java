package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.Employee;

public interface EmployeeService {
    //create 
	public void postEmp(Employee emp);
	
	
	//find all
	public List<Employee> getAll();
	
	//find By id
	public Optional<Employee>  getEmpById(Integer id);
	
	
	//update student by id
	public void updateEmpById(Employee emp);
	
	
	//deleteById
	public void deleteEmpById(Integer eid);
	
	
	//find by place
	public List<Employee> getByLocation(String loc);
	
	//find by first name
	public List<Employee> getByFirstName(String fnm);

	public List<Employee> getByLstName(String ln);
	
	
	public List<Employee> getEmpByLastNameDescOrder(String lastname);
	
	public List<Employee> getEmpByLastNameAscOrder(String lastname);
	
	
}
