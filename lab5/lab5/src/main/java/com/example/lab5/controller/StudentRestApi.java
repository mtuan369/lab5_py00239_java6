package com.example.lab5.controller;

import com.example.lab5.entity.Student;
import com.example.lab5.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/students")
public class StudentRestApi {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> findAll() {
        return studentService.findAll();
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable("id") String id) {
        return studentService.findById(id);
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return studentService.create(student);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable("id") String id, @RequestBody Student student) {
        student.setId(id); // Đảm bảo đúng ID trước khi lưu
        return studentService.update(student);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") String id) {
        studentService.deleteById(id);
    }
}