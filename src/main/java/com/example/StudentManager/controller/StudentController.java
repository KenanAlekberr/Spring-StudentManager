package com.example.StudentManager.controller;

import com.example.StudentManager.dto.request.StudentRequest;
import com.example.StudentManager.dto.response.StudentResponse;
import com.example.StudentManager.service.abstraction.StudentService;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lombok.AccessLevel.PRIVATE;

@RestController
@RequestMapping("/api/v1/student")
@FieldDefaults(level = PRIVATE, makeFinal = true)
@AllArgsConstructor
public class StudentController {
    StudentService studentService;

    @PostMapping("/post")
    public StudentResponse createStudent(@RequestBody StudentRequest studentRequest) {
        return studentService.createStudent(studentRequest);
    }

    @GetMapping("/get/{id}")
    public StudentResponse getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/getAll")
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudents();
    }
}