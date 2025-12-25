package com.example.student.student;

import java.util.ArrayList;
import java.util.List;

import com.example.student.enrollment.EnrollmentModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "students")
public class StudentModel{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Min(value = 1, message = "Roll number must be greater than 0")
	@NotNull
	private Integer rollNo;

	@NotBlank(message = "Name cannot be empty")
	private String name;

	@NotBlank(message = "Gender cannot be empty")
	private String gender;


    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EnrollmentModel> enrollments = new ArrayList<>();



	public Integer getId(){
		return this.id;
	}

	public Integer getRollNo(){
		return this.rollNo;
	}
	public void setRollNo(Integer roll){
		this.rollNo = roll;
	}

	public String getName(){
		return this.name;
	}
	public void setName(String name){
		this.name = name;
	}

	public String getGender(){
		return this.gender;
	}
	public void setGender(String gender){
		this.gender = gender;
	}


	
}
