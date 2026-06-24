package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {
    public final StudentRepository repository;
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
    public Student create(Student student) {
        return repository.save(student);
    }
    public List<Student> read() {
        return repository.findAll();
    }
    public Student getstudentbyid(int id){
        return repository.findById(id).
                orElseThrow(() -> new StudentNotFoundException("Student not found"));
    }
    public Student update(int id, Student upstudent){
        Student student= getstudentbyid(id);
        student.setName(upstudent.getName());
        student.setEmail(upstudent.getEmail());
        return repository.save(student);
    }
    public void delete(int id){
        Student student=getstudentbyid(id);
        repository.delete(student);

    }
}
