package com.sms.studentms.dto;

import com.sms.studentms.model.Student;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class StudentDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CreateRequest {

        @NotBlank(message = "First name is required")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        private String firstName;

        @NotBlank(message = "Last name is required")
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        private String lastName;

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        private String email;

        @NotBlank(message = "Roll number is required")
        private String rollNumber;

        @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be valid")
        private String phone;

        @NotBlank(message = "Department is required")
        private String department;

        @Min(value = 1, message = "Year must be at least 1")
        @Max(value = 4, message = "Year must not exceed 4")
        private Integer year;

        @NotBlank(message = "Gender is required")
        private String gender;

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        private LocalDate dateOfBirth;

        private String address;

        @DecimalMin(value = "0.0", message = "CGPA must be non-negative")
        @DecimalMax(value = "10.0", message = "CGPA must not exceed 10.0")
        private Double cgpa;

        private Student.StudentStatus status;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {

        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        private String firstName;

        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        private String lastName;

        @Email(message = "Email must be valid")
        private String email;

        @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be valid")
        private String phone;

        private String department;

        @Min(value = 1)
        @Max(value = 4)
        private Integer year;

        private String gender;

        @Past(message = "Date of birth must be in the past")
        private LocalDate dateOfBirth;

        private String address;

        @DecimalMin(value = "0.0")
        @DecimalMax(value = "10.0")
        private Double cgpa;

        private Student.StudentStatus status;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String firstName;
        private String lastName;
        private String fullName;
        private String email;
        private String rollNumber;
        private String phone;
        private String department;
        private Integer year;
        private String gender;
        private LocalDate dateOfBirth;
        private String address;
        private Double cgpa;
        private Student.StudentStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Summary {
        private Long id;
        private String fullName;
        private String email;
        private String rollNumber;
        private String department;
        private Integer year;
        private Double cgpa;
        private Student.StudentStatus status;
    }
}
