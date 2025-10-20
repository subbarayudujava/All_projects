package com.nt.service;

import java.util.List;

import com.nt.entity.Student;

public interface StudentService {
	
	Student saveStudent(Student student); // Insert the data

	List<Student> getAllStudents(); // Get all data

	Student getStudentById(Long id); // Get by ID

	Student updateStudent(Long id, Student student); // Update by ID
}