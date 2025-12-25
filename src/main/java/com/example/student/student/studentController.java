package com.example.student.student;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/student")
public class studentController {

	@Autowired
	private StudentRepository studentRepository;

	@GetMapping("/get")
	public @ResponseBody Iterable<StudentModel> getStudent(){
		return studentRepository.findAll();
	}

	@GetMapping("/get/{studentId}")
	public @ResponseBody Optional<StudentModel> getMethodName(@PathVariable Long studentId) {
		return studentRepository.findById(studentId);
	}
	
	@PostMapping("/create")
	public String createStudent(@Valid @RequestBody StudentModel newStudent) {

		studentRepository.save(newStudent);
		return "Record Saved";
	}

	

}
