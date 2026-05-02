package com.feign;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudController {
	@Autowired
	TeacherService teacherService;
	
	@GetMapping("/teacher/{id}")
	public Teacher getTeacherDetails(@PathVariable("id") Long id) {
		return teacherService.getTeacherById(id);
	}

}
