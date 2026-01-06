package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	StudentService studentService;
	@PostMapping("/save")
	public ResponseEntity<String> saveStudent(@RequestBody Student student) {
		
		this.studentService.saveStudent(student);
		return new ResponseEntity<String>("Data Saved..", HttpStatus.CREATED); 
		
	}

	@GetExchange("/get")
	public ResponseEntity<List<Student>> getAllData() {
		List<Student> list = this.studentService.getAllStudents();
		return new ResponseEntity<List<Student>>(list, HttpStatus.OK);
	}
	@GetMapping("/getById/{id}")
	public ResponseEntity<Student> getById(@PathVariable int id) {
		Student students = this.studentService.getStudentById(id);
		return new ResponseEntity<Student>(students,HttpStatus.OK);
	}
}
