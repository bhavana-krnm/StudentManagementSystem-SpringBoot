package com.example.Task8.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Task8.DAO.StudentDAO;
import com.example.Task8.Model.Student;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public Student addStudent(Student student) {
        return dao.saveStudent(student);
    }

    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    public Student getStudentById(Long studentId) {
        return dao.getStudentById(studentId);
    }

    public Student updateStudent(Long studentId, Student student) {
        return dao.updateStudent(studentId, student);
    }

    public void deleteStudent(Long studentId) {
        dao.deleteStudent(studentId);
    }
}