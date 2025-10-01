package com.example.ThucHanhSpringMVC_HienThiDanhSachSinhVien.dao;

import com.example.ThucHanhSpringMVC_HienThiDanhSachSinhVien.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentDAO extends JpaRepository<Student, Integer> {
}
