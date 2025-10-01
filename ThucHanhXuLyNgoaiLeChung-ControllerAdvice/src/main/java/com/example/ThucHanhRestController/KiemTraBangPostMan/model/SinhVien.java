package com.example.ThucHanhRestController.KiemTraBangPostMan.model;

public class SinhVien {
    private int id ;
    private String ten;
    private int tuoi;
    private String nghanhHoc;
    private double diem;

    public SinhVien() {
    }

    public SinhVien(int id, String ten, int tuoi, String nghanhHoc, double diem) {
        this.id = id;
        this.ten = ten;
        this.tuoi = tuoi;
        this.nghanhHoc = nghanhHoc;
        this.diem = diem;
    }

    //Jackson

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTen() {
        return ten;
    }
    public void setTen(String ten) {
        this.ten = ten;
    }
    public int getTuoi() {
        return tuoi;
    }
    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }
    public String getNghanhHoc() {
        return nghanhHoc;
    }
    public void setNghanhHoc(String nghanhHoc) {
        this.nghanhHoc = nghanhHoc;
    }
    public double getDiem() {
        return diem;
    }



}
