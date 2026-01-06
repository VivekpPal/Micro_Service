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

import com.example.demo.entity.Subject;
import com.example.demo.service.SubjectService;

@RestController
@RequestMapping("/subject")
public class SubjectController {
	@Autowired
	SubjectService subjectService;

	@PostMapping("/save")
	public ResponseEntity<String> saveSubject(@RequestBody Subject subject){
		this.subjectService.saveSubject(subject);
		return new ResponseEntity<String>("Data saved", HttpStatus.CREATED);
	}
	@GetMapping("/get")
	public ResponseEntity<List<Subject>> getAllSubject() {
		List<Subject> list = this.subjectService.getAllSubject();
		return new ResponseEntity<List<Subject>>(list,HttpStatus.OK);
	}
	@GetMapping("/getById/{id}")
	public ResponseEntity<Subject> getSubjectByID(@PathVariable int id) {
		Subject subject = this.subjectService.getSubjectById(id);
		return new ResponseEntity<Subject>(subject,HttpStatus.OK);
	}
}
