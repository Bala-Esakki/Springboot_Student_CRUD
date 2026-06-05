package com.veltech.veltech.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.veltech.veltech.entity.Student;
import com.veltech.veltech.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@GetMapping("getAllStudent")
	public List<Student> getAllStudent() {
		return service.getAllStudent();
	}
	
	@PostMapping("saveStudent")
	public Student saveStudent(@RequestBody Student s) {
		return service.saveStudent(s);
	}
	
	@DeleteMapping("deleteStudent/{id}")
	public String deleteStudent(@RequestParam int id) {
		return service.deleteStudent(id);
	}
	

}
