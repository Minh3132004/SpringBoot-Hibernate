package com.example.XayDungCRUDAPI_QuanLySinhVien.dao;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentDAO extends JpaRepository<Student, Integer> {
    public List<Student> findStudentByFirstName(String firstName);

    //Truy van bang firstname va lastname
    public List<Student> findStudentByFirstNameAndLastName(String firstName, String lastName);

    //Truy van cac students co firstname khac voi gia tri tim kiem
    public List<Student> findStudentByFirstNameNot(String firstName);

    //Truy van cac students co lastname khong chua gia tri tim kiem
    @Query("select s from Student s where s.lastName not LIKE ?1")
    public List<Student> findStudentByLastNameNot(String lastName);

    //Truy van bang email
    public Optional<Student> findStudentByEmail(String email);
}
