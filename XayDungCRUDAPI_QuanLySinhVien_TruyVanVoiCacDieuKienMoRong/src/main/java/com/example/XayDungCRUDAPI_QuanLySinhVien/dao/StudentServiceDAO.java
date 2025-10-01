package com.example.XayDungCRUDAPI_QuanLySinhVien.dao;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentServiceDAO {
    public List<Student> getAllStudents();
    public Student getStudentById(int id);
    public Student addStudent(Student student);
    public Student updateStudent(Student student);
    public void deleteStudentById(int id);
    public List<Student> findStudentByFirstName(String firstName);
    public List<Student> findStudentByFirstNameAndLastName(String firstName, String lastName);
    public List<Student> findStudentByFirstNameNot(String firstName);
    public List<Student> findStudentByLastNameNot(String lastName);
    public Optional<Student> findStudentByEmail(String email);
}
