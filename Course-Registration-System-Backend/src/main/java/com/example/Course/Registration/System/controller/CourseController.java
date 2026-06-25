package com.example.Course.Registration.System.controller;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

    @Autowired
    CourseService courseService;

    // Get all available courses
    @GetMapping("/courses")
    public List<Course> availableCourses() {
        return courseService.availableCourses();
    }

    // Get all enrolled students
    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledStudents() {
        return courseService.enrolledStudents();
    }

    // Register a course
    @PostMapping("/courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                               @RequestParam("emailId") String emailId,
                               @RequestParam("courseName") String courseName) {
        courseService.enrollCourse(name, emailId, courseName);
        return "Congratulations! " + name + " Enrollment Successful for " + courseName;
    }

    // Delete enrollment by ID
    @DeleteMapping("/courses/enrolled/{id}")
    public String deleteEnrollment(@PathVariable int id) {
        courseService.deleteEnrollment(id);
        return "Enrollment " + id + " deleted successfully";
    }

    // Update enrollment by ID
    @PutMapping("/courses/enrolled/{id}")
    public String updateEnrollment(@PathVariable int id,
                                   @RequestParam String name,
                                   @RequestParam String emailId,
                                   @RequestParam String courseName) {
        courseService.updateEnrollment(id, name, emailId, courseName);
        return "Enrollment " + id + " updated successfully";
    }

    // Get single enrollment by ID
    @GetMapping("/courses/enrolled/{id}")
    public CourseRegistry getEnrollment(@PathVariable int id) {
        return courseService.getEnrollmentById(id);
    }
}