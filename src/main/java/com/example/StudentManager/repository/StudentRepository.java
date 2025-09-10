package com.example.StudentManager.repository;

import com.example.StudentManager.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    boolean existsByFin(String fin);
}