package com.sms.studentms.service;

import com.sms.studentms.dto.StudentDTO;
import com.sms.studentms.model.Student;
import com.sms.studentms.response.PagedResponse;

import java.util.List;
import java.util.Map;

public interface StudentService {

    // Core CRUD
    StudentDTO.Response createStudent(StudentDTO.CreateRequest request);
    StudentDTO.Response getStudentById(Long id);
    StudentDTO.Response getStudentByEmail(String email);
    StudentDTO.Response getStudentByRollNumber(String rollNumber);
    StudentDTO.Response updateStudent(Long id, StudentDTO.UpdateRequest request);
    void deleteStudent(Long id);

    // Paginated listing
    PagedResponse<StudentDTO.Summary> getAllStudents(int page, int size, String sortBy, String direction);
    PagedResponse<StudentDTO.Summary> getStudentsByDepartment(String department, int page, int size);
    PagedResponse<StudentDTO.Summary> getStudentsByYear(Integer year, int page, int size);
    PagedResponse<StudentDTO.Summary> getStudentsByStatus(Student.StudentStatus status, int page, int size);

    // Search
    PagedResponse<StudentDTO.Summary> searchStudents(String query, int page, int size);

    // Analytics
    List<StudentDTO.Summary> getTopPerformersByDepartment(String department, int limit);
    List<StudentDTO.Summary> getStudentsByCgpaRange(Double min, Double max);
    Map<String, Object> getDashboardStats();

    // Bulk
    int bulkUpdateStatus(Student.StudentStatus status, String department, Integer year);
}
