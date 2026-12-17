package com.hcl.student.service;

import com.hcl.student.dto.*;
import com.hcl.student.entity.Student;
import com.hcl.student.entity.AcademicRecord;
import com.hcl.student.exception.BadRequestException;
import com.hcl.student.exception.ResourceNotFoundException;
import com.hcl.student.repository.StudentRepository;
import com.hcl.student.repository.DepartmentRepository;
import com.hcl.student.repository.AcademicRecordRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final AcademicRecordRepository academicRecordRepository;

    // Constructor Dependency Injection
    public StudentService(
            StudentRepository studentRepository,
            DepartmentRepository departmentRepository,
            AcademicRecordRepository academicRecordRepository) {

        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.academicRecordRepository = academicRecordRepository;
    }

    // Retrieve all students
    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Retrieve student by ID
    public StudentResponse getStudentById(Long studentId) {

        return mapToResponse(findStudent(studentId));
    }

    // Retrieve profile using Auth user ID
    public StudentResponse getStudentByUserId(Long userId) {

        Student student = studentRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student profile not found"));

        return mapToResponse(student);
    }

    // Pagination and department filtering
    public PageResponse<StudentResponse> getPagedStudents(
            int page, int size, Long departmentId) {

        if (page < 0) {
            throw new BadRequestException(
                    "Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new BadRequestException(
                    "Page size must be between 1 and 100");
        }

        Pageable pageable = PageRequest.of(
                page, size, Sort.by("studentId").ascending());

        Page<Student> studentPage;

        if (departmentId != null) {

            if (!departmentRepository.existsById(departmentId)) {
                throw new ResourceNotFoundException(
                        "Department not found");
            }

            studentPage =
                    studentRepository.findByDepartment_DepartmentId(
                            departmentId, pageable);

        } else {
            studentPage = studentRepository.findAll(pageable);
        }

        return new PageResponse<>(
                studentPage.getContent()
                        .stream()
                        .map(this::mapToResponse)
                        .toList(),
                studentPage.getNumber(),
                studentPage.getSize(),
                studentPage.getTotalElements(),
                studentPage.getTotalPages(),
                studentPage.isFirst(),
                studentPage.isLast()
        );
    }

    // Update student's own profile
    @Transactional
    public StudentResponse updateStudentProfile(
            Long userId, UpdateStudentRequest request) {

        Student student = studentRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student profile not found"));

        student.setPhone(request.phone());
        student.setSkills(request.skills().trim());

        return mapToResponse(studentRepository.save(student));
    }

    // Retrieve academic record
    public AcademicRecordResponse getAcademicRecord(
            Long studentId) {

        AcademicRecord record = academicRecordRepository
                .findByStudent_StudentId(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Academic record not found"));

        return new AcademicRecordResponse(
                record.getRecordId(),
                record.getStudent().getStudentId(),
                record.getGraduationYear(),
                record.getCgpa(),
                record.getTenthPercentage(),
                record.getTwelfthPercentage(),
                record.getActiveBacklogs()
        );
    }

    // Count students
    public long countStudents() {
        return studentRepository.count();
    }

    // Find student internally
    private Student findStudent(Long studentId) {

        return studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + studentId));
    }

    // Convert Entity to DTO
    private StudentResponse mapToResponse(Student student) {

        return new StudentResponse(
                student.getStudentId(),
                student.getUserId(),
                student.getRegisterNumber(),
                student.getDepartment().getDepartmentId(),
                student.getDepartment().getDepartmentName(),
                student.getPhone(),
                student.getSkills()
        );
    }
}