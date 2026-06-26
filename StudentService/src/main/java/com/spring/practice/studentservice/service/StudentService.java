package com.spring.practice.studentservice.service;

import com.spring.practice.studentservice.dto.StudentResponseDto;
import com.spring.practice.studentservice.entity.Student;

import java.util.List;

public interface StudentService {
    Student save(Student student);

    List<Student> getAll();

    StudentResponseDto getById(int id);

    void delete(int id);
}
