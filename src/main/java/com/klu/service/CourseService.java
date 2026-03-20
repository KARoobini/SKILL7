package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klu.entity.Course;
import com.klu.repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public Course addCourse(Course c) {
        return repo.save(c);
    }

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Optional<Course> getCourse(int id) {
        return repo.findById(id);
    }

    public Course updateCourse(int id, Course c) {
        c.setCourseId(id);
        return repo.save(c);
    }

    public void deleteCourse(int id) {
        repo.deleteById(id);
    }

    public List<Course> search(String title) {
        return repo.findByTitleContaining(title);
    }
}