package com.example.XayDungCRUDAPI_QuanLySinhVien.service;

import com.example.XayDungCRUDAPI_QuanLySinhVien.dao.StudentDAO;
import com.example.XayDungCRUDAPI_QuanLySinhVien.dao.StudentServiceDAO;
import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService implements StudentServiceDAO {

    private StudentDAO studentDAO;

    @Autowired
    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @Override
    public Student create(Student student) {
        studentDAO.create(student);
        return student;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    @Override
    public Student getStudentById(int id) {
        return studentDAO.getStudentById(id);
    }

    @Override
    public Student update(Student student) {
        return studentDAO.update(student);
    }

    @Override
    public void delete(int id) {
        studentDAO.delete(id);
    }
}
