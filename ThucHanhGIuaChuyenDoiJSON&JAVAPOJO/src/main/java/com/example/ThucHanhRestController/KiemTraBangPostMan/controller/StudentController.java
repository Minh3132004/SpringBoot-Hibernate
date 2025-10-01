package com.example.ThucHanhRestController.KiemTraBangPostMan.controller;

import com.example.ThucHanhRestController.KiemTraBangPostMan.model.SinhVien;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private List<SinhVien> listSinhVien = new ArrayList<>();

    @PostConstruct
    public void init() {
        SinhVien sv1 = new SinhVien(1,"Minh",20,"CNTT",8.8);
        SinhVien sv2 = new SinhVien(2,"Nam",20,"CNTT",8.8);
        SinhVien sv3 = new SinhVien(3,"Huy",20,"CNTT",8.8);
        listSinhVien.add(sv1);
        listSinhVien.add(sv2);
        listSinhVien.add(sv3);
    }

    @GetMapping("/{id}")
    public SinhVien getSinhVienById(@PathVariable int id) {
        for (SinhVien sv : listSinhVien) {
            if(sv.getId() == id) {
                return sv;
            }
        }
        return null;
    }

    @GetMapping("/list")
    public List<SinhVien> listSinhVien() {
        return listSinhVien;
    }

}
