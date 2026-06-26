package com.spring.practice.courseservice.service;

import com.spring.practice.courseservice.entity.Course;

import java.util.List;

public interface CourseService {
    Course save(Course course);

    List<Course> getAll();

    Course getById(int id);

    void delete(int id);
}
