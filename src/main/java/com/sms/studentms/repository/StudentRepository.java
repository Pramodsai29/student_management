package com.sms.studentms.repository;

import com.sms.studentms.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>,
        JpaSpecificationExecutor<Student> {

    // Existence checks (used before creating to avoid duplicates)
    boolean existsByEmail(String email);
    boolean existsByRollNumber(String rollNumber);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByRollNumberAndIdNot(String rollNumber, Long id);

    Optional<Student> findByEmail(String email);
    Optional<Student> findByRollNumber(String rollNumber);

    // Department queries — uses index for efficiency
    Page<Student> findByDepartment(String department, Pageable pageable);
    List<Student> findByDepartmentAndYear(String department, Integer year);

    // Status filter
    Page<Student> findByStatus(Student.StudentStatus status, Pageable pageable);

    // Year filter
    Page<Student> findByYear(Integer year, Pageable pageable);

    // Full-text search across name, email, rollNumber — optimized with LIKE using indexed columns
    @Query("SELECT s FROM Student s WHERE " +
           "LOWER(s.firstName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.lastName)  LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.email)     LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.rollNumber)LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.department)LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Student> searchStudents(@Param("query") String query, Pageable pageable);

    // CGPA range filter (optimized query)
    @Query("SELECT s FROM Student s WHERE s.cgpa BETWEEN :minCgpa AND :maxCgpa ORDER BY s.cgpa DESC")
    List<Student> findByCgpaRange(@Param("minCgpa") Double minCgpa, @Param("maxCgpa") Double maxCgpa);

    // Statistics queries
    @Query("SELECT COUNT(s) FROM Student s WHERE s.department = :department")
    Long countByDepartment(@Param("department") String department);

    @Query("SELECT AVG(s.cgpa) FROM Student s WHERE s.department = :department")
    Double averageCgpaByDepartment(@Param("department") String department);

    @Query("SELECT s.department, COUNT(s), AVG(s.cgpa) FROM Student s GROUP BY s.department")
    List<Object[]> getDepartmentStats();

    @Query("SELECT s.status, COUNT(s) FROM Student s GROUP BY s.status")
    List<Object[]> getStatusCounts();

    // Bulk status update (efficient)
    @Modifying
    @Query("UPDATE Student s SET s.status = :status WHERE s.department = :department AND s.year = :year")
    int bulkUpdateStatus(@Param("status") Student.StudentStatus status,
                         @Param("department") String department,
                         @Param("year") Integer year);

    // Top performers by department
    @Query("SELECT s FROM Student s WHERE s.department = :department ORDER BY s.cgpa DESC")
    List<Student> findTopPerformersByDepartment(@Param("department") String department, Pageable pageable);
}
