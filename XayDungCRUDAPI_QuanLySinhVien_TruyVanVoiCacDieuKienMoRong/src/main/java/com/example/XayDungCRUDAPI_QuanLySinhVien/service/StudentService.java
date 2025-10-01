package com.example.XayDungCRUDAPI_QuanLySinhVien.service;

import com.example.XayDungCRUDAPI_QuanLySinhVien.dao.StudentDAO;
import com.example.XayDungCRUDAPI_QuanLySinhVien.dao.StudentServiceDAO;
import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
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

    @Override
    public List<Student> findStudentByFirstName(String firstName) {
        return studentDAO.findStudentByFirstName(firstName);
    }

    @Override
    public List<Student> findStudentByFirstNameAndLastName(String firstName, String lastName) {
        return studentDAO.findStudentByFirstNameAndLastName(firstName, lastName);
    }

    @Override
    public List<Student> findStudentByFirstNameNot(String firstName) {
        return studentDAO.findStudentByFirstNameNot(firstName);
    }

    @Override
    public List<Student> findStudentByLastNameNot(String lastName) {
        return studentDAO.findStudentByLastNameNot(lastName);
    }

    @Override
    public Optional<Student> findStudentByEmail(String email) {
        return studentDAO.findStudentByEmail(email);
    }
}
