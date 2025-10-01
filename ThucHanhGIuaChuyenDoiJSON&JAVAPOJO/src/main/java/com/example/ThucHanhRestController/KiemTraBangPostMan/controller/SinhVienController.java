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
@RequestMapping("/sv")
public class SinhVienController {

    private List<SinhVien> listSinhVien = new ArrayList<>();

    @GetMapping("/sinhvien")
    public List<SinhVien> getSinhVien() throws Exception {
        listSinhVien.add(new SinhVien(123,"<Minh>",20,"Toan",10));
        listSinhVien.add(new SinhVien(234,"<Nam>",21,"Kinh Tieu",9));
        listSinhVien.add(new SinhVien(345,"<NAME>",22,"Kinh Tieu",8));
        return listSinhVien;
    }

    @GetMapping("/id/{id}")
    public SinhVien getSinhVienById(@PathVariable int id) {
        for (SinhVien sv : listSinhVien) {
            if (sv.getId() == id) {
                return sv;
            }
        }
        return null;
    }

    @GetMapping("/name/{name}")
    public SinhVien getSinhVienByName(@PathVariable String name) {
        for (SinhVien sv : listSinhVien) {
            if(sv.getTen().equals(name)){
                return sv;
            }
        }
        return null;
    }
}
