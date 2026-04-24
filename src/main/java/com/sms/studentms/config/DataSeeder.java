package com.sms.studentms.config;

import com.sms.studentms.model.Student;
import com.sms.studentms.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(StudentRepository repo) {
        return args -> {
            if (repo.count() > 0) {
                log.info("Database already seeded. Skipping.");
                return;
            }

            List<Student> students = List.of(
                Student.builder().firstName("Arjun").lastName("Sharma").email("arjun.sharma@kmit.in")
                    .rollNumber("22B91A0501").phone("9876543210").department("Computer Science")
                    .year(3).gender("Male").dateOfBirth(LocalDate.of(2003, 5, 14))
                    .cgpa(9.2).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Priya").lastName("Reddy").email("priya.reddy@kmit.in")
                    .rollNumber("22B91A0502").phone("9876543211").department("Computer Science")
                    .year(3).gender("Female").dateOfBirth(LocalDate.of(2003, 8, 22))
                    .cgpa(8.9).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Karthik").lastName("Nair").email("karthik.nair@kmit.in")
                    .rollNumber("21B91A0401").phone("9876543212").department("Electronics")
                    .year(4).gender("Male").dateOfBirth(LocalDate.of(2002, 3, 10))
                    .cgpa(7.8).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Sneha").lastName("Patel").email("sneha.patel@kmit.in")
                    .rollNumber("23B91A0601").phone("9876543213").department("Mechanical")
                    .year(2).gender("Female").dateOfBirth(LocalDate.of(2004, 11, 5))
                    .cgpa(8.1).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Rohit").lastName("Kumar").email("rohit.kumar@kmit.in")
                    .rollNumber("20B91A0301").phone("9876543214").department("Civil")
                    .year(4).gender("Male").dateOfBirth(LocalDate.of(2001, 7, 19))
                    .cgpa(6.5).status(Student.StudentStatus.GRADUATED).build(),

                Student.builder().firstName("Ananya").lastName("Singh").email("ananya.singh@kmit.in")
                    .rollNumber("22B91A0503").phone("9876543215").department("Computer Science")
                    .year(3).gender("Female").dateOfBirth(LocalDate.of(2003, 1, 30))
                    .cgpa(9.7).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Vikas").lastName("Gupta").email("vikas.gupta@kmit.in")
                    .rollNumber("23B91A0602").phone("9876543216").department("Information Technology")
                    .year(2).gender("Male").dateOfBirth(LocalDate.of(2004, 6, 15))
                    .cgpa(7.4).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Lakshmi").lastName("Rao").email("lakshmi.rao@kmit.in")
                    .rollNumber("21B91A0402").phone("9876543217").department("Electronics")
                    .year(4).gender("Female").dateOfBirth(LocalDate.of(2002, 9, 8))
                    .cgpa(8.6).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Nikhil").lastName("Verma").email("nikhil.verma@kmit.in")
                    .rollNumber("22B91A0504").phone("9876543218").department("Computer Science")
                    .year(3).gender("Male").dateOfBirth(LocalDate.of(2003, 4, 25))
                    .cgpa(8.3).status(Student.StudentStatus.ACTIVE).build(),

                Student.builder().firstName("Divya").lastName("Menon").email("divya.menon@kmit.in")
                    .rollNumber("24B91A0701").phone("9876543219").department("Information Technology")
                    .year(1).gender("Female").dateOfBirth(LocalDate.of(2005, 2, 12))
                    .cgpa(null).status(Student.StudentStatus.ACTIVE).build()
            );

            repo.saveAll(students);
            log.info("Seeded {} sample students into the database.", students.size());
        };
    }
}
