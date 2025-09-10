package com.example.StudentManager.service.abstraction;

import com.example.StudentManager.dto.request.StudentRequest;
import com.example.StudentManager.dto.response.StudentResponse;

import java.util.List;

public interface StudentService {
    StudentResponse createStudent(StudentRequest request);

    StudentResponse getStudentById(Long id);

    List<StudentResponse> getAllStudents();
}