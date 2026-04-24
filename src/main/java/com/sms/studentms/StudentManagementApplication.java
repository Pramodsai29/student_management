package com.sms.studentms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class StudentManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentManagementApplication.class, args);
        System.out.println("====================================================");
        System.out.println("  Student Management System — Running on port 8082  ");
        System.out.println("  Swagger UI: http://localhost:8082/swagger-ui.html  ");
        System.out.println("====================================================");
    }
}
