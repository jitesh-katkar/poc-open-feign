package com.feign;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TeacherService{

	 private final TeacherClient teacherClient;
	 
	public Teacher getTeacherById(Long id) {
		return teacherClient.getTeacherById(id);
	}

}
