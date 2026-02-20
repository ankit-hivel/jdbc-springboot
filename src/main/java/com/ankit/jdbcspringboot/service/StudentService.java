package com.ankit.jdbcspringboot.service;

import com.ankit.jdbcspringboot.model.Student;
import com.ankit.jdbcspringboot.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepo repo;

    public StudentRepo getRepo() {
        return repo;
    }

    @Autowired
    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }

    public void addStudent(Student s){
        System.out.println("saving student...");
        repo.save(s);
    }

    public List<Student> getStudents() {
        return repo.findAll();
    }
}
