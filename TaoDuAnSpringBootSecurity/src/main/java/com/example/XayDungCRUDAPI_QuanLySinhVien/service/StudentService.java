package com.example.XayDungCRUDAPI_QuanLySinhVien.service;

import com.example.XayDungCRUDAPI_QuanLySinhVien.dao.StudentDAO;
import com.example.XayDungCRUDAPI_QuanLySinhVien.dao.StudentServiceDAO;
import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class StudentService implements StudentServiceDAO {
    private final StudentDAO studentDAO;

    @Autowired
    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @Transactional
    @Override
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    @Transactional
    @Override
    public Student getStudentById(int id) {
        return studentDAO.getById(id);
    }

    @Transactional
    @Override
    public Student addStudent(Student student) {
        return studentDAO.saveAndFlush(student);
    }

    @Transactional
    @Override
    public Student updateStudent(Student student) {
        return studentDAO.saveAndFlush(student);
    }

    @Transactional
    @Override
    public void deleteStudentById(int id) {
        studentDAO.deleteById(id);
    }
}
