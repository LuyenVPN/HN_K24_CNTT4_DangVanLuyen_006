package org.example.hackathon_de06.service;

import org.example.hackathon_de06.model.entity.Course;
import org.example.hackathon_de06.repository.CourseRepository;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course getCourse(String courseId) {
        return courseRepository.findById(Long.parseLong(courseId)).orElseThrow(() -> new RuntimeException("Course not found"));
    }
}
