package com.hcl.student.repository;

import com.hcl.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository
        extends JpaRepository<Student, Long> {

    Optional<Student> findByUserId(Long userId);

    Optional<Student> findByRegisterNumber(String registerNumber);

    Page<Student> findByDepartment_DepartmentId(
            Long departmentId, Pageable pageable);

    boolean existsByUserId(Long userId);

    boolean existsByRegisterNumber(String registerNumber);
}