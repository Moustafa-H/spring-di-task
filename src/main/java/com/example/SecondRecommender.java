package com.example;

import org.example.Course;
import org.example.CourseRecommender;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

//@Component
public class SecondRecommender implements CourseRecommender {
    private List<Course> courses = new ArrayList<>();

    public SecondRecommender() {
        this.courses.add(new Course(6, "Python Programming", "A complete Python course from beginner to pro", "Frank Lee"));
        this.courses.add(new Course(7, "Databases & SQL", "Learn how to design and query databases", "Grace Kim"));
        this.courses.add(new Course(8, "DevOps Essentials", "Understand CI/CD, Docker, and cloud deployment", "Hassan Ahmed"));
        this.courses.add(new Course(9, "Mobile App Development", "Build Android apps using Kotlin", "Ivy Chen"));
        this.courses.add(new Course(10, "Machine Learning Intro", "Fundamentals of machine learning using scikit-learn", "Jake Wilson"));
    }

    public List<Course> recommendedCourses() {
        return this.courses;
    }
}
