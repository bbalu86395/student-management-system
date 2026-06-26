package com.spring.practice.courseservice.service;

import com.spring.practice.courseservice.Exception.CourseNotFoundException;
import com.spring.practice.courseservice.entity.Course;
import com.spring.practice.courseservice.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImplementation implements CourseService {

    private final CourseRepository repository;

    public CourseServiceImplementation(CourseRepository repository) {
        this.repository = repository;
    }

    @Override
    public Course save(Course course) {
        return repository.save(course);
    }

    @Override
    public List<Course> getAll() {
        return repository.findAll();
    }

    @Override
    public Course getById(int id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException("Course not found with id : " + id));
    }

    @Override
    public void delete(int id) {
        Course course = repository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException("Course not found with id : " + id));

        repository.delete(course);
    }
}