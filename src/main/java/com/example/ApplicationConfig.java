package com.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.example")
public class ApplicationConfig {
//    @Bean
//    public CourseService courseService(@Qualifier("secondRecommender") CourseRecommender recommender) {
//        return new CourseService(recommender);
//    }
//
//    @Bean
//    @Primary
//    public FirstRecommender firstRecommender() {
//        return new FirstRecommender();
//    }
//
//    @Bean
//    public SecondRecommender secondRecommender() {
//        return new SecondRecommender();
//    }
}
