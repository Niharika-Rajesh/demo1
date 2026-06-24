package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService Service;
    public StudentController(StudentService Service){
        this.Service = Service;
    }
    @PostMapping
    public ResponseEntity<Student> createstudent(@Valid @RequestBody Student student){
        Student newstudent=Service.create(student);
        return new ResponseEntity<>(newstudent, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Student>> getstudents(){
        return ResponseEntity.ok(Service.read());

    }
    @PutMapping("/{id}")
    public ResponseEntity<Student> updatestudent(@PathVariable int id,@Valid @RequestBody Student student){
        return ResponseEntity.ok(Service.update(id,student));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletestudent(@PathVariable int id){
        Service.delete(id);
        return ResponseEntity.ok("deleted successfully");
    }

}
