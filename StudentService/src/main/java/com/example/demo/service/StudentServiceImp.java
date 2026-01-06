package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentOfRepository;

@Service
public class StudentServiceImp implements StudentService {

	@Autowired
	StudentOfRepository studentOfRepository;
	
	
	
	@Override
	public void saveStudent(Student student) {
		this.studentOfRepository.save(student);
		
	}

	@Override
	public List<Student> getAllStudents() {
		return this.studentOfRepository.findAll();
	}

	@Override
	public Student getStudentById(int id) {
		Optional<Student> optional = this.studentOfRepository.findById(id);
		return optional.get();
	}

}
