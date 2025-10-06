package com.jaqs.springcoredemo.config;

import com.jaqs.springcoredemo.common.Coach;
import com.jaqs.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// configuration class
@Configuration
public class SportConfig {

    // SwimCoach bean configuration
    @Bean
    public Coach swimCoach() {
        return new SwimCoach();
    }
}
