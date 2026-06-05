package com.veltech.veltech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.veltech.veltech.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{

}
