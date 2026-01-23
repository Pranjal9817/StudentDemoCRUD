package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Student;

public interface StudentService {

	void add(Student student);

	List<Student> display();

	Student delete(Integer id);

	void update(Student student, Integer id);

	List<Student> searchByClassTeacherName(String classTeacherName);

	List<Student> searchByDivision(String division);

}
