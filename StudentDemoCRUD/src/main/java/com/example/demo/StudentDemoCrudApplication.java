package com.example.demo;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import com.example.demo.service.StudentServiceImpl;

@SpringBootApplication
public class StudentDemoCrudApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(StudentDemoCrudApplication.class, args);

        Scanner sc = new Scanner(System.in);
        StudentService ss = context.getBean(StudentServiceImpl.class);

        while (true) {

            System.out.println("""
                    1. Add 
                    2. Display 
                    3. Delete 
                    4. Update 
                    5. Search By Class Teacher
                    6. Search By Division
                    7. Exit
                    Enter your choice:
                    """);

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.println("Enter Student Details");

                    System.out.print("Roll No: ");
                    Integer roll = sc.nextInt();

                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("DOB: ");
                    String dob = sc.next();

                    System.out.print("Marks: ");
                    Float marks = sc.nextFloat();

                    System.out.print("Class Teacher: ");
                    String teacher = sc.next();

                    System.out.print("Course: ");
                    String course = sc.next();

                    System.out.print("Division: ");
                    String division = sc.next();

                    ss.add(new Student(roll, name, dob, marks, teacher, course, division));
                    break;

                case 2:
                    List<Student> students = ss.display();
                    students.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter Roll No to delete: ");
                    roll = sc.nextInt();

                    if (ss.delete(roll) == null) {
                        System.out.println("Student Not Found!");
                    } else {
                        System.out.println("Student Deleted!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll No to update: ");
                    roll = sc.nextInt();

                    System.out.print("New Name: ");
                    name = sc.next();

                    System.out.print("New DOB: ");
                    dob = sc.next();

                    System.out.print("New Marks: ");
                    marks = sc.nextFloat();

                    System.out.print("New Class Teacher: ");
                    teacher = sc.next();

                    System.out.print("New Course: ");
                    course = sc.next();

                    System.out.print("New Division: ");
                    division = sc.next();

                    ss.update(new Student(roll, name, dob, marks, teacher, course, division), roll);
                   
                    break;

                case 5:
                    System.out.print("Enter Class Teacher Name: ");
                    teacher = sc.next();

                    List<Student> byTeacher = ss.searchByClassTeacherName(teacher);
                    byTeacher.forEach(System.out::println);
                    break;

                case 6:
                    System.out.print("Enter Division: ");
                    division = sc.next();

                    List<Student> byDivision = ss.searchByDivision(division);
                    byDivision.forEach(System.out::println);
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
