package com.nt.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.nt.entity.Student;
import com.nt.repository.StudentRepository;

@Controller
public class GraphqlController {
    @Autowired
    private StudentRepository repository;

    @QueryMapping
    public List<Student> getStudents() {
        return repository.findAll();
    }

    @QueryMapping
    public Student getStudentById(@Argument Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }
}