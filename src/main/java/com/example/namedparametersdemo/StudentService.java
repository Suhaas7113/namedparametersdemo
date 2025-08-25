package com.example.namedparametersdemo;


import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public int save(Student emp) {
        return studentRepository.save(emp);
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(int id) {
        return studentRepository.findById(id);
    }

    public int update(Student emp) {
        return studentRepository.update(emp);
    }

    public int delete(int id) {
        return studentRepository.delete(id);
    }
}

