package com.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "teacher-data", url = "http://localhost:8002")
public interface TeacherClient {
	@GetMapping("/teachers/{id}")
    Teacher getTeacherById(@PathVariable("id") Long diadff);

}
