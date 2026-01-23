package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Student;

@Service
public class StudentServiceImpl implements StudentService {

    private List<Student> students = new ArrayList<>();

    @Override
    public void add(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> display() {
        return students;
    }

    @Override
    public Student delete(Integer roll) {
        Student del = null;

        for (Student s : students) {
            if (s.getRoll().equals(roll)) {
                del = s;
                students.remove(s);
                break;
            }
        }
        return del;
    }

    @Override
    public void update(Student student, Integer roll) {
        delete(roll);
        add(student);
    }

    @Override
    public List<Student> searchByClassTeacherName(String classTeacher) {
        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getClass_teacher().equalsIgnoreCase(classTeacher)) {
                result.add(s);
            }
        }
        return result;
    }

    @Override
    public List<Student> searchByDivision(String division) {
        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDivision().equalsIgnoreCase(division)) {
                result.add(s);
            }
        }
        return result;
    }
}
