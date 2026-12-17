package com.hcl.student.controller;

import com.hcl.student.dto.*;
import com.hcl.student.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Retrieve all students
    @GetMapping
    @PreAuthorize("hasRole('PLACEMENT_OFFICER')")
    public ResponseEntity<List<StudentResponse>> getAllStudents() {

        return ResponseEntity.ok(
                studentService.getAllStudents());
    }

    // Retrieve student by ID
    @GetMapping("/{studentId}")
    @PreAuthorize("hasRole('PLACEMENT_OFFICER')")
    public ResponseEntity<StudentResponse> getStudentById(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                studentService.getStudentById(studentId));
    }

    // Retrieve own profile
    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentResponse> getMyProfile(
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = Long.valueOf(jwt.getSubject());

        return ResponseEntity.ok(
                studentService.getStudentByUserId(userId));
    }

    // Update own profile
    @PutMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentResponse> updateMyProfile(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody UpdateStudentRequest request) {

        Long userId = Long.valueOf(jwt.getSubject());

        return ResponseEntity.ok(
                studentService.updateStudentProfile(
                        userId, request));
    }

    // Pagination and department filtering
    @GetMapping("/paged")
    @PreAuthorize("hasRole('PLACEMENT_OFFICER')")
    public ResponseEntity<PageResponse<StudentResponse>>
    getPagedStudents(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long departmentId) {

        return ResponseEntity.ok(
                studentService.getPagedStudents(
                        page, size, departmentId));
    }

    // Retrieve academic record
    @GetMapping("/{studentId}/academic")
    @PreAuthorize("hasRole('PLACEMENT_OFFICER')")
    public ResponseEntity<AcademicRecordResponse>
    getAcademicRecord(@PathVariable Long studentId) {

        return ResponseEntity.ok(
                studentService.getAcademicRecord(studentId));
    }

    // Retrieve own academic record
    @GetMapping("/me/academic")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<AcademicRecordResponse>
    getMyAcademicRecord(@AuthenticationPrincipal Jwt jwt) {

        Long userId = Long.valueOf(jwt.getSubject());

        StudentResponse student =
                studentService.getStudentByUserId(userId);

        return ResponseEntity.ok(
                studentService.getAcademicRecord(
                        student.studentId()));
    }

    // Count students
    @GetMapping("/count")
    @PreAuthorize("hasRole('PLACEMENT_OFFICER')")
    public ResponseEntity<Long> countStudents() {

        return ResponseEntity.ok(
                studentService.countStudents());
    }
}