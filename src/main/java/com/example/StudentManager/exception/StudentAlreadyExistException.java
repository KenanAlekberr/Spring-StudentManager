package com.example.StudentManager.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.CONFLICT;

@ResponseStatus(value = CONFLICT)
public class StudentAlreadyExistException extends RuntimeException {
  public StudentAlreadyExistException(String message) {
    super(message);
  }
}