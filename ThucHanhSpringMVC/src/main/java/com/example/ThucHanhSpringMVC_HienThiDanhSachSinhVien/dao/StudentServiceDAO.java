package com.example.ThucHanhSpringMVC_HienThiDanhSachSinhVien.dao;

import com.example.ThucHanhSpringMVC_HienThiDanhSachSinhVien.model.Student;


import java.util.List;

public interface StudentServiceDAO {
    public List<Student> getAllStudents();
    public Student getStudentById(int id);
    public Student addStudent(Student student);
    public Student updateStudent(Student student);
    public void deleteStudentById(int id);
}
