package com.example.demo.service;



import java.util.List;

import com.example.demo.entity.Student;


public interface StudentService {

	//crud method
	
	public void saveStudent(Student student);
	public List<Student> getAllStudents();
	public Student getStudentById(int id);
}
