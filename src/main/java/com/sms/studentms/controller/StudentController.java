package com.sms.studentms.controller;

import com.sms.studentms.dto.StudentDTO;
import com.sms.studentms.model.Student;
import com.sms.studentms.response.ApiResponse;
import com.sms.studentms.response.PagedResponse;
import com.sms.studentms.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Student API", description = "Complete CRUD and analytics for student management")
public class StudentController {

    private final StudentService studentService;

    // ── CREATE ────────────────────────────────────────────────────────────────

    @PostMapping
    @Operation(summary = "Create a new student")
    public ResponseEntity<ApiResponse<StudentDTO.Response>> createStudent(
            @Valid @RequestBody StudentDTO.CreateRequest request) {
        StudentDTO.Response response = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Student created successfully", response));
    }

    // ── READ ──────────────────────────────────────────────────────────────────

    @GetMapping
    @Operation(summary = "Get all students (paginated)")
    public ResponseEntity<ApiResponse<PagedResponse<StudentDTO.Summary>>> getAllStudents(
            @RequestParam(defaultValue = "0")   int page,
            @RequestParam(defaultValue = "10")  int size,
            @RequestParam(defaultValue = "id")  String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        PagedResponse<StudentDTO.Summary> data = studentService.getAllStudents(page, size, sortBy, direction);
        return ResponseEntity.ok(ApiResponse.success("Students retrieved successfully", data));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID")
    public ResponseEntity<ApiResponse<StudentDTO.Response>> getStudentById(
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(studentService.getStudentById(id)));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get student by email")
    public ResponseEntity<ApiResponse<StudentDTO.Response>> getStudentByEmail(
            @PathVariable String email) {
        return ResponseEntity.ok(ApiResponse.success(studentService.getStudentByEmail(email)));
    }

    @GetMapping("/roll/{rollNumber}")
    @Operation(summary = "Get student by roll number")
    public ResponseEntity<ApiResponse<StudentDTO.Response>> getStudentByRollNumber(
            @PathVariable String rollNumber) {
        return ResponseEntity.ok(ApiResponse.success(studentService.getStudentByRollNumber(rollNumber)));
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    @PutMapping("/{id}")
    @Operation(summary = "Update student by ID (full/partial update)")
    public ResponseEntity<ApiResponse<StudentDTO.Response>> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO.UpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Student updated successfully",
                studentService.updateStudent(id, request)));
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete student by ID")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.success("Student deleted successfully", null));
    }

    // ── FILTER ────────────────────────────────────────────────────────────────

    @GetMapping("/department/{department}")
    @Operation(summary = "Get students by department")
    public ResponseEntity<ApiResponse<PagedResponse<StudentDTO.Summary>>> getByDepartment(
            @PathVariable String department,
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                studentService.getStudentsByDepartment(department, page, size)));
    }

    @GetMapping("/year/{year}")
    @Operation(summary = "Get students by year")
    public ResponseEntity<ApiResponse<PagedResponse<StudentDTO.Summary>>> getByYear(
            @PathVariable Integer year,
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                studentService.getStudentsByYear(year, page, size)));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get students by status")
    public ResponseEntity<ApiResponse<PagedResponse<StudentDTO.Summary>>> getByStatus(
            @PathVariable Student.StudentStatus status,
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                studentService.getStudentsByStatus(status, page, size)));
    }

    // ── SEARCH ────────────────────────────────────────────────────────────────

    @GetMapping("/search")
    @Operation(summary = "Search students by name, email, roll number, or department")
    public ResponseEntity<ApiResponse<PagedResponse<StudentDTO.Summary>>> searchStudents(
            @RequestParam String query,
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                studentService.searchStudents(query, page, size)));
    }

    // ── ANALYTICS ─────────────────────────────────────────────────────────────

    @GetMapping("/analytics/top-performers")
    @Operation(summary = "Get top performers by department")
    public ResponseEntity<ApiResponse<List<StudentDTO.Summary>>> getTopPerformers(
            @RequestParam String department,
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(ApiResponse.success(
                studentService.getTopPerformersByDepartment(department, limit)));
    }

    @GetMapping("/analytics/cgpa-range")
    @Operation(summary = "Get students within a CGPA range")
    public ResponseEntity<ApiResponse<List<StudentDTO.Summary>>> getByCgpaRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        return ResponseEntity.ok(ApiResponse.success(
                studentService.getStudentsByCgpaRange(min, max)));
    }

    @GetMapping("/analytics/dashboard")
    @Operation(summary = "Get dashboard statistics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardStats() {
        return ResponseEntity.ok(ApiResponse.success(studentService.getDashboardStats()));
    }

    // ── BULK ──────────────────────────────────────────────────────────────────

    @PatchMapping("/bulk/status")
    @Operation(summary = "Bulk update student status by department and year")
    public ResponseEntity<ApiResponse<String>> bulkUpdateStatus(
            @RequestParam Student.StudentStatus status,
            @RequestParam String department,
            @RequestParam Integer year) {
        int count = studentService.bulkUpdateStatus(status, department, year);
        return ResponseEntity.ok(ApiResponse.success("Bulk update complete",
                count + " student(s) updated to " + status));
    }
}
