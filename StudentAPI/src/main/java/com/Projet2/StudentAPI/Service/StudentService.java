package com.Projet2.StudentAPI.Service;


import com.Projet2.StudentAPI.Model.Student;
import com.Projet2.StudentAPI.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository rep;

    public List<Student> getAllStudents() {
        return rep.findAll();
    }

    public Student getStudentById(Long id) {
        return rep.findById(id).orElse(null);
    }

    public Student addStudent(Student student) {
        return rep.save(student);
    }

    public Student updateStudent(Student student) {
        return rep.save(student);
    }

    public void deleteById(Long id) {
        rep.deleteById(id);
    }
}
