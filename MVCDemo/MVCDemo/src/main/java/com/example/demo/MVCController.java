package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MVCController {
	
	@GetMapping("/welcome")
	public String sayWelcome() {
		return "welcome.html";
	}
	
	@GetMapping("/date")
	public String getDate(Model model) {
		model.addAttribute("d", new java.util.Date());
		return "first";
		
	}
     
	@GetMapping("/")
	 public String sayHello() {
		 return "index";
	 }
	
	
}
