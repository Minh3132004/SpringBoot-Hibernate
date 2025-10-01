package com.example.XayDungCRUDAPI_QuanLySinhVien.controller;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import com.example.XayDungCRUDAPI_QuanLySinhVien.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Component
@RestController
@RequestMapping("/api")
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private StudentService studentService ;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService ;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents(Student student){
        log.info("Get all students successful");
        return studentService.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable int id){
        return studentService.getStudentById(id);
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student){
        student.setId(id);
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable  int id) {
        studentService.deleteStudentById(id);
    }

}
