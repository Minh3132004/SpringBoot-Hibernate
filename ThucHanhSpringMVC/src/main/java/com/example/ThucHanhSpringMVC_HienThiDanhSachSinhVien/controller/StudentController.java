package com.example.ThucHanhSpringMVC_HienThiDanhSachSinhVien.controller;

import com.example.ThucHanhSpringMVC_HienThiDanhSachSinhVien.model.Student;
import com.example.ThucHanhSpringMVC_HienThiDanhSachSinhVien.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {
    private StudentService studentService ;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService ;
    }

    @GetMapping("/list")
    public String getAllStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }

    @GetMapping("/createStudent")
    public String createStudent(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        return "students-add-form";
    }

    @PostMapping("/save")
    public String addStudent(@ModelAttribute("student") Student student){
                studentService.addStudent(student);

                //Chuyen huong
                return "redirect:/students/list";
    }

    @GetMapping("/update")
    public String updateStudent(@RequestParam("id") int id, Model model){
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        return "students-update-form";
    }

    @PostMapping("/updateStudent")
    public String updateStudent(@ModelAttribute("student") Student student){
        studentService.updateStudent(student);
        return "redirect:/students/list";
    }

    @GetMapping("/delete")
    public String deleteStudent(@RequestParam("id") int id){
        studentService.deleteStudentById(id);
        return "redirect:/students/list";
    }

}
