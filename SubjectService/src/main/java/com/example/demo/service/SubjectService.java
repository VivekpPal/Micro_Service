package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Subject;

public interface SubjectService {

	//methods
	
	public void saveSubject(Subject subject);
	
	public List<Subject> getAllSubject();
	
	public Subject getSubjectById(int id);
}
