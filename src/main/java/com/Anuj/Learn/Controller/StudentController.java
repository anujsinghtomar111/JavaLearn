package com.Anuj.Learn.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Anuj.Learn.Models.StudentModel;
import com.Anuj.Learn.Services.StudentService;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class StudentController {

	@Autowired
	StudentService studentservice;

	@GetMapping("/student_form")
	public String student_form(Model model) {
		model.addAttribute("student", new StudentModel());
		model.addAttribute("students", studentservice.getAllstudents());
		return "StudentForm";
	}

	@PostMapping("/save")
	public String save(StudentModel student) {
		studentservice.saveStudent(student);
		return "redirect:/student_form";
	}

	@GetMapping("/edit/{id}")
	public String editStudent(@PathVariable Integer id, Model model) {
		model.addAttribute("student", studentservice.getStudentById(id));
		model.addAttribute("students", studentservice.getAllstudents());
		return "StudentForm";
	}
}
