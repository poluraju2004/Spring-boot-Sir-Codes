package com.example.demoapp.rest;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {
	
	@GetMapping("/cities")
	public List<String> getMetros(){
		return Arrays.asList("Hyd","Blr","Che","Delhi", "Mum","Kol");
	}

}
