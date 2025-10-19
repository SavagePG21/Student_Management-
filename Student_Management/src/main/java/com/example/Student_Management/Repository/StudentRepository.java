package com.example.Student_Management.Repository;

import com.example.Student_Management.Model.Student;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {

    List<Student> findByEmailEndingWith(String domain);

}
