package com.example;

import org.example.Course;
import org.example.CourseRecommender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private CourseRecommender courseRecommender;

//    @Autowired
    public CourseService(CourseRecommender cr) {
        courseRecommender = cr;
    }

//    @Autowired
//    public void setCourseRecommender(CourseRecommender cr) {
//        courseRecommender = cr;
//    }

    List<Course> getRecommendedCourses() {
        return courseRecommender.recommendedCourses();
    }
}
