package com.example.student.course;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;




@RestController
@RequestMapping("/course")
public class CourseController {

	@Autowired
	private CourseRepository courseRepository;

	@PostMapping("/create")
	public String createCourse(@RequestBody CourseModel course) {
		courseRepository.save(course);
		return "Course Created";
	}

	@GetMapping("/get")
	public @ResponseBody Iterable<CourseModel> getCourse() {
		return courseRepository.findAll();
	}
	
	
	
}
