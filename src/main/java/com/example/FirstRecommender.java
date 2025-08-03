package com.example;

import org.example.Course;
import org.example.CourseRecommender;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

//@Component
//@Primary
public class FirstRecommender implements CourseRecommender {
    private List<Course> courses = new ArrayList<>();

    public FirstRecommender() {
        this.courses.add(new Course(1, "Java for Beginners", "An introduction to Java programming", "Alice Johnson"));
        this.courses.add(new Course(2, "Web Development 101", "Learn the basics of HTML, CSS, and JavaScript", "Bob Smith"));
        this.courses.add(new Course(3, "Data Structures", "Master common data structures in computer science", "Carlos Diaz"));
        this.courses.add(new Course(4, "Spring Boot Crash Course", "Build REST APIs with Spring Boot", "Diana Evans"));
        this.courses.add(new Course(5, "React Basics", "Learn how to build UIs using React", "Ella Brown"));
    }

    public List<Course> recommendedCourses() {
        return this.courses;
    }
}
