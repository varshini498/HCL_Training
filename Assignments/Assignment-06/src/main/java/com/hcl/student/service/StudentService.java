package com.hcl.student.service;

import com.hcl.student.entity.Student;
import com.hcl.student.dto.StudentDTO;
import com.hcl.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;
import com.hcl.student.dto.StudentPatchDTO;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Student not found with ID: " + id));
    }

   
    public Student addStudent(StudentDTO dto) {
        Student student = new Student();

        student.setName(dto.name());
        student.setDepartment(dto.department());
        student.setMarks(dto.marks());

        return repository.save(student);
    }

   
    public Student updateStudent(Long id, StudentDTO dto) {
        Student student = getStudentById(id);

        student.setName(dto.name());
        student.setDepartment(dto.department());
        student.setMarks(dto.marks());

        return repository.save(student);
    }

  
    public Student patchStudent(Long id, StudentPatchDTO dto) {
        Student student = getStudentById(id);

        if (dto.name() != null) {
            student.setName(dto.name());
        }

        if (dto.department() != null) {
            student.setDepartment(dto.department());
        }

        if (dto.marks() != null) {
            student.setMarks(dto.marks());
        }

        return repository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        repository.delete(student);
    }
}