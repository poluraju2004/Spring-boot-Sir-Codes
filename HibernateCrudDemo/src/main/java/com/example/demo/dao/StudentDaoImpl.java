package com.example.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class StudentDaoImpl implements StudentDao {

	private EntityManager theEntityManager;

	@Autowired
	public StudentDaoImpl(EntityManager theEntityManager) {
		this.theEntityManager = theEntityManager;
	}

	@Override
	@Transactional
	public void save(Student theStudent) {
		theEntityManager.persist(theStudent);

	}

	@Override
	public Student findById(Integer id) {
		Student s = theEntityManager.find(Student.class, id);
		return s;
	}

	@Override
	public List<Student> findAll() {
		TypedQuery<Student> query = theEntityManager.createQuery("FROM Student", Student.class);
		List<Student> students = query.getResultList();
		return students;
	}

	@Override
	public List<Student> findByLastName(String theLastName) {
		TypedQuery<Student> query = theEntityManager.createQuery("FROM Student where lastName =: theData",
				Student.class);
		query.setParameter("theData", theLastName);
		return query.getResultList();
	}

	@Override
	@Transactional
	public void updateStudentById(Integer id) {
		Student s = theEntityManager.find(Student.class, id);
		if (s == null) {
			return;
		}
		s.setEmail("work@gamil.com");
		theEntityManager.merge(s);
	}

	@Override
	@Transactional
	public void deleteStudentById(Integer id) {
		Student s = theEntityManager.find(Student.class, id);
		theEntityManager.remove(s);

	}

}
