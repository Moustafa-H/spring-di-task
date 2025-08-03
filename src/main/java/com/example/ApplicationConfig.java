package com.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.example.CourseRecommender;
import org.example.Recommender;

@Configuration
//@ComponentScan("com.example")
public class ApplicationConfig {
    @Bean
    public CourseService courseService(@Qualifier("fourthRecommender") CourseRecommender recommender) {
        return new CourseService(recommender);
    }

    @Bean
    @Primary
    public FirstRecommender firstRecommender() {
        return new FirstRecommender();
    }

    @Bean
    public SecondRecommender secondRecommender() {
        return new SecondRecommender();
    }

    @Bean
    public Recommender thirdRecommender() {
        return new Recommender();
    }

    @Bean
    public ModifiedRecommender fourthRecommender() {
        return new ModifiedRecommender();
    }
}
