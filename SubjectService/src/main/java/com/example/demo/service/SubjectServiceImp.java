package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Subject;
import com.example.demo.repository.SubjetRepository;

@Service
public class SubjectServiceImp implements SubjectService{

	@Autowired  SubjetRepository subjetRepository;
	
	
	@Override
	public void saveSubject(Subject subject) {
		this.subjetRepository.save(subject);
		
	}

	@Override
	public List<Subject> getAllSubject() {
		return this.subjetRepository.findAll();
	}

	@Override
	public Subject getSubjectById(int id) {
		Optional<Subject> optional = this.subjetRepository.findById(id);
		return optional.get();
	}
	
	

}
