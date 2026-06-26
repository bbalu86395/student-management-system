package com.spring.practice.studentservice.service;

import com.spring.practice.studentservice.Exception.StudentNotFoundException;
import com.spring.practice.studentservice.client.CourseFeignClient;
import com.spring.practice.studentservice.dto.CourseDto;
import com.spring.practice.studentservice.dto.StudentResponseDto;
import com.spring.practice.studentservice.entity.Student;
import com.spring.practice.studentservice.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImplementation implements StudentService {

    private final StudentRepository repository;
    private final CourseFeignClient courseFeignClient;

    public StudentServiceImplementation(StudentRepository repository, CourseFeignClient courseFeignClient) {
        this.repository = repository;
        this.courseFeignClient = courseFeignClient;
    }

    @Override
    public Student save(Student student) {
        return repository.save(student);
    }

    @Override
    public List<Student> getAll() {
        return repository.findAll();
    }

    @Override
    public StudentResponseDto getById(int id) {
        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id : " + id));

        CourseDto courseDto = courseFeignClient.getCourseById(student.getCourseId().intValue());
        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setId(student.getId());
        studentResponseDto.setName(student.getName());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setCourseDto(courseDto);
        return studentResponseDto;
    }

    @Override
    public void delete(int id) {
        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id : " + id));

        repository.delete(student);
    }
}
