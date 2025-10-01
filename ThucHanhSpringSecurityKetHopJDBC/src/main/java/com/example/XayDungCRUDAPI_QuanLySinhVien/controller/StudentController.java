package com.example.XayDungCRUDAPI_QuanLySinhVien.controller;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import com.example.XayDungCRUDAPI_QuanLySinhVien.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Component
@RestController
@RequestMapping("/api")
public class StudentController {
    private StudentService studentService ;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService ;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents(Student student){
        return studentService.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable int id){
        return studentService.getStudentById(id);
    }

    //Khong cho nhap Id , neu nhap Id thi se tro thanh phuong thuc Update
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    //Phai nhap Id , neu khong se tro thanh phuong thuc insert
    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student){
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable  int id) {
        studentService.deleteStudentById(id);
    }

}
