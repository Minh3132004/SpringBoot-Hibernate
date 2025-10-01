package com.example.XayDungCRUDAPI_QuanLySinhVien.controller;

import com.example.XayDungCRUDAPI_QuanLySinhVien.dao.StudentServiceDAO;
import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    private StudentServiceDAO studentServiceDAO;

    @Autowired
    public StudentController(StudentServiceDAO studentServiceDAO) {
        this.studentServiceDAO = studentServiceDAO;
    }

    @PostMapping("/student")
    public Student insert(@RequestBody Student student) {
        studentServiceDAO.create(student);
        return student;
    }

    @GetMapping("/student")
    public List<Student> getAllStudent() {
        return studentServiceDAO.getAllStudents();
    }

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {
        return studentServiceDAO.getStudentById(id);
    }

    @PutMapping("/student/{id}")
    public Student update(@RequestBody Student student, @PathVariable int id) {
        student.setId(id);
        return studentServiceDAO.update(student);
    }

    @DeleteMapping("/student/{id}")
    public void delete(@PathVariable int id) {
        studentServiceDAO.delete(id);
    }

}
