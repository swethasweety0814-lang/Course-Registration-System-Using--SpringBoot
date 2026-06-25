package com.example.Course.Registration.System.service;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRegistryRepo;
import com.example.Course.Registration.System.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    @Autowired
    CourseRegistryRepo courseRegistryRepo;

    // Get all available courses
    public List<Course> availableCourses() {
        return courseRepo.findAll();
    }

    // Get all enrolled students
    public List<CourseRegistry> enrolledStudents() {
        return courseRegistryRepo.findAll();
    }

    // Enroll a student in a course
    public void enrollCourse(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry = new CourseRegistry(name, emailId, courseName);
        courseRegistryRepo.save(courseRegistry);
    }

    // Delete enrollment by ID
    public void deleteEnrollment(int id) {
        courseRegistryRepo.deleteById(id);
    }

    // Update enrollment details
    public void updateEnrollment(int id, String name, String emailId, String courseName) {
        CourseRegistry existing = courseRegistryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment ID " + id + " not found"));

        existing.setName(name);
        existing.setEmailId(emailId);
        existing.setCourseName(courseName);

        courseRegistryRepo.save(existing);
    }

    // Get enrollment by ID
    public CourseRegistry getEnrollmentById(int id) {
        return courseRegistryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment ID " + id + " not found"));
    }
}