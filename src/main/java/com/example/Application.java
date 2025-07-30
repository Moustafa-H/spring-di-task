package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);

//        CourseService courseService = (CourseService) context.getBean("courseService");
        CourseService courseService = context.getBean(CourseService.class);
        System.out.println(courseService.getRecommendedCourses());
    }
}
