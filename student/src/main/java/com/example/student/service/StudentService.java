package com.example.student.service;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import com.example.student.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student save(Student student) {
        return repo.save(student);
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    public Student update(Long id, Student newStudent) {
        Student existing = getById(id);
        existing.setName(newStudent.getName());
        existing.setEmail(newStudent.getEmail());
        existing.setCourse(newStudent.getCourse());
        return repo.save(existing);
    }

    public void delete(Long id) {
        Student student = getById(id);
        repo.delete(student);
    }
}