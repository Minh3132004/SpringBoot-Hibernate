package com.example.ThucHanhRestController.KiemTraBangPostMan.controller;

import com.example.ThucHanhRestController.KiemTraBangPostMan.exception.SinhVienException;
import com.example.ThucHanhRestController.KiemTraBangPostMan.model.ErrorRespond;
import com.example.ThucHanhRestController.KiemTraBangPostMan.model.SinhVien;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sv")
public class SinhVienController {

    private List<SinhVien> listSinhVien = new ArrayList<>();

    @GetMapping("/sinhvien")
    @PostConstruct
    public List<SinhVien> getSinhVien() throws Exception {
        SinhVien sv1 = new SinhVien(123,"<Minh>",20,"Toan",10);
        SinhVien sv2 = new SinhVien(234,"<Nam>",21,"Kinh Tieu",9);
        SinhVien sv3 = new SinhVien(345,"<NAME>",22,"Kinh Tieu",8);
        listSinhVien.add(sv1);
        listSinhVien.add(sv2);
        listSinhVien.add(sv3);
        return listSinhVien;
    }

    @GetMapping("/id/{id}")
    public SinhVien getSinhVienById(@PathVariable int id) {
        SinhVien result = null;
        for (SinhVien sv : listSinhVien) {
            if (sv.getId() == id) {
                result = sv;
                return sv;
            }
        }
        if(result == null){
            throw new SinhVienException("Khong tim thay sinh vien");
        }
        return null;
    }

    @GetMapping("/name/{name}")
    public SinhVien getSinhVienByName(@PathVariable String name) {
        SinhVien result = null;
        for (SinhVien sv : listSinhVien) {
            if(sv.getTen().equals(name)){
                result = sv;
                return sv;
            }
        }
        if(result == null){
            throw new SinhVienException("Khong tim thay sinh vien");
        }
        return result;
    }

    @ExceptionHandler
    public ResponseEntity<ErrorRespond> batLoi(Exception ex){
        ErrorRespond errorRespond = new ErrorRespond(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorRespond);
    }
}
