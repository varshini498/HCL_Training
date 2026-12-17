package com.hcl.student.repository;

import com.hcl.student.entity.AcademicRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AcademicRecordRepository
        extends JpaRepository<AcademicRecord, Long> {

    Optional<AcademicRecord> findByStudent_StudentId(
            Long studentId);
}