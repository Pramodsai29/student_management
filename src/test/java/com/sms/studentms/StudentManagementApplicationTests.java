package com.sms.studentms;

import com.sms.studentms.dto.StudentDTO;
import com.sms.studentms.model.Student;
import com.sms.studentms.repository.StudentRepository;
import com.sms.studentms.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class StudentManagementApplicationTests {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void contextLoads() {
        assertThat(studentService).isNotNull();
    }

    @Test
    void createAndRetrieveStudent() {
        StudentDTO.CreateRequest req = StudentDTO.CreateRequest.builder()
                .firstName("Test").lastName("User")
                .email("testuser@test.com").rollNumber("TEST001")
                .phone("9000000001").department("Computer Science")
                .year(2).gender("Male").dateOfBirth(LocalDate.of(2003, 1, 1))
                .cgpa(8.5).status(Student.StudentStatus.ACTIVE)
                .build();

        StudentDTO.Response created = studentService.createStudent(req);
        assertThat(created.getId()).isNotNull();
        assertThat(created.getFullName()).isEqualTo("Test User");

        StudentDTO.Response fetched = studentService.getStudentById(created.getId());
        assertThat(fetched.getEmail()).isEqualTo("testuser@test.com");

        studentService.deleteStudent(created.getId());
    }

    @Test
    void dashboardStatsNotNull() {
        var stats = studentService.getDashboardStats();
        assertThat(stats).isNotNull();
        assertThat(stats).containsKey("totalStudents");
    }
}
