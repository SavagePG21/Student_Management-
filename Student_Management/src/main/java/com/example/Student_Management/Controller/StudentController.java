package com.example.Student_Management.Controller;


import com.example.Student_Management.Model.Student;
import com.example.Student_Management.Repository.StudentRepository;
import com.example.Student_Management.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Students")
public class StudentController {
    @Autowired
    private StudentService service;

    @GetMapping("/domain/{domain}")
    public List<Student> getStudentsByDomain(@PathVariable String domain){
       return service.getStudentByDomain(domain);
    }

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student){
        return service.addStudent(student);
    }

    @GetMapping("/getAll")
    public List<Student> getAllStudents(){

        return service.getAllStudents();
    }

    @GetMapping("/getById/{id}")
    public Student getStudentById(@PathVariable("id") Long Id){
        return service.getStudentById(Id);
    }

    @PutMapping("UPDATE/{id}")
    public Student updateStudent(@PathVariable  Long id,@Valid @RequestBody Student student){
        return service.updateStudent(id,student);
    }


    @DeleteMapping("DELETE/{id}")
    public Student deleteStudent(@PathVariable Long id) {
        return service.deleteStudent(id);
    }











}
