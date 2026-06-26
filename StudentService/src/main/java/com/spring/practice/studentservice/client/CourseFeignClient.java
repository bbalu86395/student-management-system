package com.spring.practice.studentservice.client;

import com.spring.practice.studentservice.dto.CourseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "courseService")
public interface CourseFeignClient {

    @GetMapping("/course/{id}")
    CourseDto getCourseById(@PathVariable int id);
}
