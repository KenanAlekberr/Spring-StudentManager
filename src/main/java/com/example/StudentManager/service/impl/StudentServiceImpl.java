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

        StudentEntity student = new StudentEntity();

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setAge(request.getAge());
        student.setEmail(request.getEmail());
        student.setFin(request.getFin());

        StudentEntity saveStudent = repository.save(student);

        return new StudentResponse(
                saveStudent.getId(),
                saveStudent.getFirstName(),
                saveStudent.getLastName(),
                saveStudent.getAge(),
                saveStudent.getEmail(),
                saveStudent.getFin()
        );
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