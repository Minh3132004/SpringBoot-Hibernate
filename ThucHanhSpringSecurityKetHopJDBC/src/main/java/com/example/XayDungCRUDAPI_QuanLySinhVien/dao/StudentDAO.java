package com.example.XayDungCRUDAPI_QuanLySinhVien.dao;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentDAO extends JpaRepository<Student, Integer> {
}
