package com.example.TaoDuAnHibernateVaJPATrongSpringBoot.dao;

import com.example.TaoDuAnHibernateVaJPATrongSpringBoot.model.SinhVien;

import java.util.List;

public interface SinhVienDAO {
    public void insertSinhVien(SinhVien sinhVien);
    public SinhVien findSinhVienById(int id);
    public List<SinhVien> findAllSinhVien();
    public String getTenSinhVienById(int id);
    public List<SinhVien> findSinhVienByName(String ten);
    public SinhVien updateSinhVien(SinhVien sinhVien);
    public int updateAllTen(String ten);
    public void deleteSinhVien(int id);
    public void deleteSinhVienByName(String ten);
}
