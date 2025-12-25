package com.example.student.enrollment;

import java.time.LocalDateTime;

import com.example.student.course.CourseModel;
import com.example.student.student.StudentModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;


@Entity
@Table(name = "enrollments",
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"student_id", "course_id"})
       })
public class EnrollmentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private StudentModel student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private CourseModel course;

    @Column(name = "enrolled_at", nullable = false, updatable = false)
    private LocalDateTime enrolledAt;

    @PrePersist
    protected void onCreate() {
        this.enrolledAt = LocalDateTime.now();
    }


    public void setStudent(StudentModel student){
        this.student = student;
    }

    public void setCourse(CourseModel course){
        this.course = course;
    }

    public StudentModel getStudent(){
        return this.student;
    }
    public CourseModel getCourse(){
        return this.course;
    }
    
}
