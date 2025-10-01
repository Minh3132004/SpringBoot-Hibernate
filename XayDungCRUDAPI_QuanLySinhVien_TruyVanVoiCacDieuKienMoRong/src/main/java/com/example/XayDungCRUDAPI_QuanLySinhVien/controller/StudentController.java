package com.example.XayDungCRUDAPI_QuanLySinhVien.controller;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import com.example.XayDungCRUDAPI_QuanLySinhVien.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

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

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student){
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable  int id) {
        studentService.deleteStudentById(id);
    }

    @GetMapping("/findFirstName/{firstName}")
    public List<Student> findStudentByFirstName(@PathVariable String firstName){
        return studentService.findStudentByFirstName(firstName);
    }

    @GetMapping("/findNotFirstName/{firstName}")
    public List<Student> findStudentByFirstNameNot(@PathVariable String firstName){
        return studentService.findStudentByFirstNameNot(firstName);
    }

    @GetMapping("/findFirstNameAndLastName/{firstName}/{lastName}")
    public List<Student> findStudentByFirstNameAndLastName(@PathVariable String firstName, @PathVariable String lastName){
        return studentService.findStudentByFirstNameAndLastName(firstName, lastName);
    }

    @GetMapping("/findNotLastName/{lastName}")
    public List<Student> findStudentByLastNameNot(@PathVariable String lastName){
        return studentService.findStudentByLastNameNot(lastName);
    }

    @GetMapping("/findByEmail/{email}")
    public Optional<Student> findStudentByEmail(@PathVariable String email){
        return studentService.findStudentByEmail(email);
    }
}
