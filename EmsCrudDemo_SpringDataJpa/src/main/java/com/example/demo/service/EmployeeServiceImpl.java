package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmployeeDao;

import jakarta.transaction.Transactional;


@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	 @Autowired
     private EmployeeDao theEmployeeDao;
     
//     public EmployeeServiceImpl(EmployeeDao theEmployeeDao ) {
//    	  this.theEmployeeDao = theEmployeeDao;
//     }
	@Override
	@Transactional
	public void postEmp(Employee emp) {
		
		theEmployeeDao.save(emp);
	}
	@Override
	public List<Employee> getAll() {
		
		return theEmployeeDao.findAll();
	}
	@Override
	public Optional<Employee> getEmpById(Integer id) {
		return theEmployeeDao.findById(id);
	
	}
	@Override
	public void updateEmpById(Employee emp) {
		theEmployeeDao.save(emp);
	}
	@Override
	public void deleteEmpById(Integer eid) {
		theEmployeeDao.deleteById(eid);
		
	}
	
	@Override
	public List<Employee> getByLocation(String loc) {
		return theEmployeeDao.findByPlace(loc);
		
	}
	
	@Override 
	public List<Employee> getByFirstName(String fnm){
		return theEmployeeDao.findByFirstName(fnm);
	}
	@Override
	public List<Employee> getByLstName(String ln) {
		return theEmployeeDao.findByLastName(ln);
	}
	@Override
	public List<Employee> getEmpByLastNameDescOrder(String lastname) {
				return  theEmployeeDao.findByLastNameOrderByFirstNameDesc(lastname);
	}
	@Override
	public List<Employee> getEmpByLastNameAscOrder(String lastname) {
		return  theEmployeeDao.findByLastNameOrderByFirstNameAsc(lastname);
	}
	
	
	
	
	

}
