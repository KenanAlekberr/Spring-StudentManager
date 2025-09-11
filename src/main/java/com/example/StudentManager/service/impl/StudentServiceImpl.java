package com.example.StudentManager.service.impl;

import com.example.StudentManager.dto.request.StudentRequest;
import com.example.StudentManager.dto.response.StudentResponse;
import com.example.StudentManager.entity.StudentEntity;
import com.example.StudentManager.exception.StudentAlreadyExistException;
import com.example.StudentManager.exception.StudentNotFoundException;
import com.example.StudentManager.repository.StudentRepository;
import com.example.StudentManager.service.abstraction.StudentService;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static lombok.AccessLevel.PRIVATE;

@Service
@FieldDefaults(level = PRIVATE, makeFinal = true)
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {
    StudentRepository repository;

    @Override
    public StudentResponse createStudent(StudentRequest request) {
        if (repository.existsByFin(request.getFin()))
            throw new StudentAlreadyExistException("Student with this FIN already exists!");

        StudentEntity student = StudentEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .age(request.getAge())
                .email(request.getEmail())
                .fin(request.getFin())
                .build();

        repository.save(student);

        return StudentResponse.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .age(student.getAge())
                .email(student.getEmail())
                .fin(student.getFin())
                .build();
    }

    @Override
    public StudentResponse getStudentById(Long id) {
        StudentEntity student = repository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found by id: " + id));

        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getAge(),
                student.getEmail(),
                student.getFin()
        );
    }

    @Override
    public List<StudentResponse> getAllStudents() {
        List<StudentEntity> students = repository.findAll();
        List<StudentResponse> studentResponses = new ArrayList<>();

        for (StudentEntity student : students) {
            studentResponses.add(new StudentResponse(
                    student.getId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getAge(),
                    student.getEmail(),
                    student.getFin()
            ));
        }

        return studentResponses;
    }
}