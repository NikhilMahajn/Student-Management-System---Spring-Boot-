package com.example.student.enrollment;

import org.springframework.web.bind.annotation.RestController;

import com.example.student.course.CourseModel;
import com.example.student.course.CourseRepository;
import com.example.student.student.StudentModel;
import com.example.student.student.StudentRepository;

import jakarta.websocket.server.PathParam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;


class EnrollDto{
	public Long studentId;

	public Long courseId;

}

@RestController
@RequestMapping("/enroll")
public class EnrollmentController {

	@Autowired
	private EnrollmentRepository enrollmentRepository;
	
	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private CourseRepository courseRepository;

	@PostMapping("/enroll-student")
	public String createCourse(@RequestBody EnrollDto request) {
		StudentModel student = studentRepository.findById(request.studentId).orElseThrow(() -> new RuntimeException("Student not found"));;
		CourseModel course = courseRepository.findById(request.courseId).orElseThrow(() -> new RuntimeException("Course not found"));;

		EnrollmentModel enroll = new EnrollmentModel();
		enroll.setStudent(student);
		enroll.setCourse(course);
		enrollmentRepository.save(enroll);
		return "enrollment savedCreated";
	}

	@GetMapping("/get/{studentId}")
	public List<EnrollmentModel> getEnrollmentStudent(@PathVariable Long studentId) {
		return enrollmentRepository.findByStudentId(studentId);
	}

	@GetMapping("/get")
	public List<EnrollmentModel> getEnrollnments() {
		return enrollmentRepository.findAll();
	}

	
	
	
}
