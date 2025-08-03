package com.example;

import org.example.Course;
import org.example.Recommender;

import java.util.ArrayList;
import java.util.List;

public class ModifiedRecommender extends Recommender {
    private List<Course> courses = new ArrayList<>();

    public ModifiedRecommender() {
        this.courses.add(new Course(4, "Spring Boot Crash Course", "Build REST APIs with Spring Boot", "Diana Evans"));
        this.courses.add(new Course(5, "React Basics", "Learn how to build UIs using React", "Ella Brown"));
        this.courses.add(new Course(6, "Python Programming", "A complete Python course from beginner to pro", "Frank Lee"));
        this.courses.add(new Course(7, "Databases & SQL", "Learn how to design and query databases", "Grace Kim"));
        this.courses.add(new Course(8, "DevOps Essentials", "Understand CI/CD, Docker, and cloud deployment", "Hassan Ahmed"));
    }

    public List<Course> recommendedCourses() {
        return this.courses;
    }
}
