package com.klu.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.Student;
import com.klu.exception.InvalidInputException;
import com.klu.exception.StudentNotFoundException;
import com.klu.repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentRepository repo;

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){

        if(id <= 0){
            throw new InvalidInputException("Invalid Student ID");
        }

        Optional<Student> student = repo.findById(id);

        if(student.isEmpty()){
            throw new StudentNotFoundException("Student with ID "+id+" not found");
        }

        return student.get();
    }
}