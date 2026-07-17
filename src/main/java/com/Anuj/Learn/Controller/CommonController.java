package com.Anuj.Learn.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CommonController {
	
	@GetMapping("/")
	public String index() {
		return "index";
	}

	@GetMapping("/teacher_form")
	public String teacher_form() {
		return "TeacherForm";
	}
	
}
