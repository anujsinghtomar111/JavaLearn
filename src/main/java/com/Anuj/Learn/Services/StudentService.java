package com.Anuj.Learn.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Anuj.Learn.Models.StudentModel;
import com.Anuj.Learn.Repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentrepository;

	public StudentModel saveStudent(StudentModel student){
		return studentrepository.save(student);
	}

	public List<StudentModel> getAllstudents() {
		return studentrepository.findAll();
	}

	public StudentModel getStudentById(Integer id) {
		return studentrepository.findById(id).orElse(null);
	}


}
