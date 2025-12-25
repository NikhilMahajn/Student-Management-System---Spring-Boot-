package com.example.student.enrollment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface EnrollmentRepository extends JpaRepository<EnrollmentModel, Long> {
	List<EnrollmentModel> findByStudentId(Long studentId);
}
