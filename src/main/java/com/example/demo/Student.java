package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/student")
public class Student {
	
	@GetMapping("/study")
	public String study(Model m) {
		m.addAttribute("message", "Hello Student from Model");
		return "index";
	}

}
