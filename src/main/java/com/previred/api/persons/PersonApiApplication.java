package com.previred.api.persons;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.previred.api.persons.repository")
public class PersonApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(PersonApiApplication.class, args);
    }
}