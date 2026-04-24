package com.sms.studentms.serviceImpl;

import com.sms.studentms.exception.DuplicateResourceException;
import com.sms.studentms.exception.ResourceNotFoundException;
import com.sms.studentms.dto.StudentDTO;
import com.sms.studentms.model.Student;
import com.sms.studentms.repository.StudentRepository;
import com.sms.studentms.response.PagedResponse;
import com.sms.studentms.service.StudentService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional(readOnly = true)
public class StudentServiceImpl implements StudentService {
    
private final StudentRepository studentRepository;

public StudentServiceImpl(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
}

private StudentDTO.Response toResponse(Student s) {
    return StudentDTO.Response.builder()
            .id(s.getId())
            .firstName(s.getFirstName())
            .lastName(s.getLastName())
            .fullName(s.getFirstName() + " " + s.getLastName())
            .email(s.getEmail())
            .rollNumber(s.getRollNumber())
            .phone(s.getPhone())
            .department(s.getDepartment())
            .year(s.getYear())
            .gender(s.getGender())
            .dateOfBirth(s.getDateOfBirth())
            .address(s.getAddress())
            .cgpa(s.getCgpa())
            .status(s.getStatus())
            .createdAt(s.getCreatedAt())
            .updatedAt(s.getUpdatedAt())
            .build();
}

private StudentDTO.Summary toSummary(Student s) {
    return StudentDTO.Summary.builder()
            .id(s.getId())
            .fullName(s.getFirstName() + " " + s.getLastName())
            .email(s.getEmail())
            .rollNumber(s.getRollNumber())
            .department(s.getDepartment())
            .year(s.getYear())
            .cgpa(s.getCgpa())
            .status(s.getStatus())
            .build();
}

private Pageable buildPageable(int page, int size, String sortBy, String direction) {
    Sort sort = direction.equalsIgnoreCase("DESC")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();
    return PageRequest.of(page, Math.min(size, 100), sort);
}

@Override
@Transactional
public StudentDTO.Response createStudent(StudentDTO.CreateRequest request) {
    if (studentRepository.existsByEmail(request.getEmail())) {
        throw new DuplicateResourceException("Email already exists");
    }
    if (studentRepository.existsByRollNumber(request.getRollNumber())) {
        throw new DuplicateResourceException("Roll number already exists");
    }

    Student student = Student.builder()
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .email(request.getEmail())
            .rollNumber(request.getRollNumber())
            .phone(request.getPhone())
            .department(request.getDepartment())
            .year(request.getYear())
            .gender(request.getGender())
            .dateOfBirth(request.getDateOfBirth())
            .address(request.getAddress())
            .cgpa(request.getCgpa())
            .status(Student.StudentStatus.ACTIVE)
            .build();

    return toResponse(studentRepository.save(student));
}

@Override
public StudentDTO.Response getStudentById(Long id) {
    return toResponse(studentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found")));
}

@Override
public StudentDTO.Response getStudentByEmail(String email) {
    return toResponse(studentRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found")));
}

@Override
public StudentDTO.Response getStudentByRollNumber(String rollNumber) {
    return toResponse(studentRepository.findByRollNumber(rollNumber)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found")));
}

@Override
@Transactional
public StudentDTO.Response updateStudent(Long id, StudentDTO.UpdateRequest request) {
    Student student = studentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

    if (request.getEmail() != null &&
            studentRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
        throw new DuplicateResourceException("Email already in use");
    }

    if (request.getFirstName() != null) student.setFirstName(request.getFirstName());
    if (request.getLastName() != null) student.setLastName(request.getLastName());
    if (request.getEmail() != null) student.setEmail(request.getEmail());
    if (request.getPhone() != null) student.setPhone(request.getPhone());
    if (request.getDepartment() != null) student.setDepartment(request.getDepartment());
    if (request.getYear() != null) student.setYear(request.getYear());
    if (request.getGender() != null) student.setGender(request.getGender());
    if (request.getDateOfBirth() != null) student.setDateOfBirth(request.getDateOfBirth());
    if (request.getAddress() != null) student.setAddress(request.getAddress());
    if (request.getCgpa() != null) student.setCgpa(request.getCgpa());
    if (request.getStatus() != null) student.setStatus(request.getStatus());

    return toResponse(studentRepository.save(student));
}

@Override
@Transactional
public void deleteStudent(Long id) {
    if (!studentRepository.existsById(id)) {
        throw new ResourceNotFoundException("Student not found");
    }
    studentRepository.deleteById(id);
}

@Override
public PagedResponse<StudentDTO.Summary> getAllStudents(int page, int size, String sortBy, String direction) {
    return PagedResponse.from(
            studentRepository.findAll(buildPageable(page, size, sortBy, direction))
                    .map(this::toSummary)
    );
}

@Override
public PagedResponse<StudentDTO.Summary> getStudentsByDepartment(String department, int page, int size) {
    return PagedResponse.from(
            studentRepository.findByDepartment(department, PageRequest.of(page, size))
                    .map(this::toSummary)
    );
}

@Override
public PagedResponse<StudentDTO.Summary> getStudentsByYear(Integer year, int page, int size) {
    return PagedResponse.from(
            studentRepository.findByYear(year, PageRequest.of(page, size))
                    .map(this::toSummary)
    );
}

@Override
public PagedResponse<StudentDTO.Summary> getStudentsByStatus(Student.StudentStatus status, int page, int size) {
    return PagedResponse.from(
            studentRepository.findByStatus(status, PageRequest.of(page, size))
                    .map(this::toSummary)
    );
}

@Override
public PagedResponse<StudentDTO.Summary> searchStudents(String query, int page, int size) {
    return PagedResponse.from(
            studentRepository.searchStudents(query, PageRequest.of(page, size))
                    .map(this::toSummary)
    );
}

@Override
public List<StudentDTO.Summary> getTopPerformersByDepartment(String department, int limit) {
    return studentRepository.findTopPerformersByDepartment(department, PageRequest.of(0, limit))
            .stream().map(this::toSummary).collect(Collectors.toList());
}

@Override
public List<StudentDTO.Summary> getStudentsByCgpaRange(Double min, Double max) {
    return studentRepository.findByCgpaRange(min, max)
            .stream().map(this::toSummary).collect(Collectors.toList());
}

@Override
public Map<String, Object> getDashboardStats() {
    Map<String, Object> stats = new LinkedHashMap<>();

    stats.put("totalStudents", studentRepository.count());
    stats.put("departmentStats", studentRepository.getDepartmentStats().stream()
            .map(row -> {
                Map<String, Object> department = new LinkedHashMap<>();
                department.put("department", row[0]);
                department.put("count", row[1]);
                department.put("averageCgpa", row[2]);
                return department;
            })
            .collect(Collectors.toList()));
    stats.put("statusCounts", studentRepository.getStatusCounts().stream()
            .collect(Collectors.toMap(
                    row -> row[0].toString(),
                    row -> row[1],
                    (existing, replacement) -> existing,
                    LinkedHashMap::new
            )));

    return stats;
}

@Override
@Transactional
public int bulkUpdateStatus(Student.StudentStatus status, String department, Integer year) {
    return studentRepository.bulkUpdateStatus(status, department, year);
}


}
