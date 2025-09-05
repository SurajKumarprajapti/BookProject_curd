package com.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExepchekController {
	
	@GetMapping("/demo")
	public String getMsg(Model model) {
		model.addAttribute("msg", "Welcome to the Exception check!");
		int i=1/0;
		return "demo";
	}

}
