package com.example.SpringMVC_JSP.controller;

import com.example.SpringMVC_JSP.dao.StudentServiceDAO;
import com.example.SpringMVC_JSP.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/student")

public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private StudentServiceDAO studentServiceDAO;

    @Autowired
    public StudentController(StudentServiceDAO studentServiceDAO) {
        this.studentServiceDAO = studentServiceDAO;
    }

    @GetMapping("/getlistStudents")
    public String getAllStudents(Model model) {
        List<Student> studentList = studentServiceDAO.getAllStudents();
        model.addAttribute("studentList", studentList);
        log.info("getAllStudents");
        return "listStudents";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("student", new Student());
        log.info("chuyen huong thanh cong");
        return "addStudent";
    }

    @PostMapping("/addStudent")
    public String addStudent(@ModelAttribute("student") Student student) {
        log.info("Student received: " + student); // Thêm log để kiểm tra
        studentServiceDAO.addStudent(student);
        return "redirect:/student/getlistStudents";
    }

    @GetMapping("/showUpdate")
    public String showUpdate(@RequestParam("id") int id , Model model){

        Student student = studentServiceDAO.getStudentById(id);
        model.addAttribute("student", student);

        return "updateStudent";
    }

    @PostMapping("/updateStudent/{id}")
    public String updateStudent(@ModelAttribute Student student) {
        studentServiceDAO.updateStudent(student);
        return "redirect:/student/getlistStudents";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        studentServiceDAO.deleteStudentById(id);
        return "redirect:/student/getlistStudents";
    }
}
