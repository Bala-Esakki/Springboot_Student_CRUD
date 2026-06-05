package com.veltech.veltech.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.veltech.veltech.entity.Student;
import com.veltech.veltech.repository.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	StudentRepo repo;
	
	
	public Student saveStudent(Student s) {
		return repo.save(s);
	}
	
	public List<Student> getAllStudent(){
		return repo.findAll();
	}
	
	public Student getStudentById(int id) {
		Optional<Student> o = repo.findById(id);
		if(o!=null) {
			return o.get();
		}else {
			return null;
		}
	}
	
	public String deleteStudent(int id) {
		Optional<Student> o = repo.findById(id);
		
		if(o!=null) {
			repo.deleteById(id);
			return id+" ID has been deleted...";
		}else {
			return id+" ID has not been found...";
		}
	}
}
