package com.example.Student_Management.Service;

import com.example.Student_Management.Model.Student;
import com.example.Student_Management.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentService {

    @Autowired
    private StudentRepository service;

    public List<Student> getAllStudents() {
        return service.findAll();
    }

    public Student addStudent(Student s) {
        return service.save(s);
    }

    public Student getStudentById(Long Id) {
        return service.findById(Id)
                .orElseThrow(() -> new RuntimeException("Student with id: " + Id + " Not Found"));
    }

    public Student updateStudent(Long Id, Student newStudent) {
        Student existing = getStudentById(Id);
        existing.setName(newStudent.getName());
        existing.setEmail(newStudent.getEmail());
        return service.save(existing);
    }

    public Student deleteStudent(Long Id) {
        Student existing = getStudentById(Id);
        service.deleteById(Id);
        return existing;
    }

    public List<Student> getStudentByDomain(String domain) {
        return service.findByEmailEndingWith("@" + domain);
    }
}

