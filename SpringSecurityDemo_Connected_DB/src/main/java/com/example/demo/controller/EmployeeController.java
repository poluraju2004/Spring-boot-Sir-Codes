package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	
	private EmployeeService theEmployeeService;
	
	public EmployeeController(EmployeeService EmployeeService ) {
		this.theEmployeeService= EmployeeService;
	}
	
	
	@PostMapping("/employees")
	public String addEmp(@RequestBody Employee emp) {
		theEmployeeService.postEmp(emp);
		return "emp added success";
	}
	
	@GetMapping("/employees")
	public List<Employee> getAllEmp(){
		return  theEmployeeService.getAll();
	}
	
	@GetMapping("/employees/{eid}")
	public Optional<Employee> getEmployeeById(@PathVariable("eid") Integer id) {
		return theEmployeeService.getEmpById(id);
	}
	
	
	@PutMapping("/employees/{eid}")
	public String updateEmpById(@PathVariable Integer eid, @RequestBody Employee emp) {
		Optional<Employee> e = theEmployeeService.getEmpById(eid);
		if(e!= null) {
			theEmployeeService.updateEmpById(emp);
		}
		return "emp updated success";
	}
	
	
	@DeleteMapping("/employees/{eid}")
	public String deleteById(@PathVariable Integer eid) {
		theEmployeeService.deleteEmpById(eid);
		return "deleted success";
	}
	
	
	@GetMapping("/employees/loc/{location}")
	public List<Employee> getEmpByPlace(@PathVariable String location){
		return theEmployeeService.getByLocation(location);
	}
	
	
	@GetMapping("/employees/firstName/{fnm}")
	public List<Employee> getByEmpFirstName(@PathVariable String fnm){
		return theEmployeeService.getByFirstName(fnm);
	}
	@GetMapping("/employees/lastname/{lnm}")
	public List<Employee> getByemplastName(@PathVariable String lnm){
		return theEmployeeService.getByLstName(lnm);
	}
	
	
	@GetMapping("/employees/lastname/desc/{lastName}")
	public List<Employee> getEmployeeByLastNameOrderByDesc(@PathVariable String lastName){
		return theEmployeeService.getEmpByLastNameDescOrder(lastName);
	}
	
	
	@GetMapping("/employees/lastname/asc/{lastName}")
	public List<Employee> getEmployeeByLastNameOrderByAsc(@PathVariable String lastName){
		return theEmployeeService.getEmpByLastNameAscOrder(lastName);
	}

}
