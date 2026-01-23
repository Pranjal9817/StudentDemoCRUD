package com.example.demo.model;

public class Student {
	private Integer roll;
	private String name;
	private String dob;
	private Float marks;
	private String class_teacher;
	private String course;
	private String division;

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(Integer roll, String name, String dob, Float marks, String class_teacher, String course,
			String division) {
		super();
		this.roll = roll;
		this.name = name;
		this.dob = dob;
		this.marks = marks;
		this.class_teacher = class_teacher;
		this.course = course;
		this.division = division;
	}

	public Integer getRoll() {
		return roll;
	}

	public void setRoll(Integer roll) {
		this.roll = roll;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public Float getMarks() {
		return marks;
	}

	public void setMarks(Float marks) {
		this.marks = marks;
	}

	public String getClass_teacher() {
		return class_teacher;
	}

	public void setClass_teacher(String class_teacher) {
		this.class_teacher = class_teacher;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}

	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", dob=" + dob + ", marks=" + marks + ", class_teacher="
				+ class_teacher + ", course=" + course + ", division=" + division + "]";
	}

}
