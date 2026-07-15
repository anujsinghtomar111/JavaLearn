package com.Anuj.Learn.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.Anuj.Learn.Models.StudentModel;
import com.Anuj.Learn.Services.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	StudentService studentservice;
	
	@GetMapping("/student_form")
	public String student_form(Model model) {
		List<StudentModel> students = studentservice.getAllstudents();
		model.addAttribute("students", students);
		return "StudentForm";
	}
	
	@PostMapping("/save")
	public String save(StudentModel student) {
		studentservice.saveStudent(student);
		return "redirect:/student_form";
	}
}
