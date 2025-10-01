package com.example.XayDungCRUDAPI_QuanLySinhVien.dao;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;

import java.util.List;

public interface StudentServiceDAO {
    public Student create(Student student);
    public List<Student> getAllStudents();
    public Student getStudentById(int id);
    public Student update(Student student);
    public void delete(int id);
}
