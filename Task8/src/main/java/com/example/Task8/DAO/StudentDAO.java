package com.example.Task8.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.Task8.Model.Student;
import com.example.Task8.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long studentId) {
        return repository.findById(studentId).orElse(null);
    }

    public Student updateStudent(Long studentId, Student student) {

        Student oldData = repository.findById(studentId).orElseThrow();

        oldData.setName(student.getName());
        oldData.setEmail(student.getEmail());
        oldData.setPhone(student.getPhone());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());

        return repository.save(oldData);
    }

    public void deleteStudent(Long studentId) {
        repository.deleteById(studentId);
    }
}