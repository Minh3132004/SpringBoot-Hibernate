package com.example.XayDungCRUDAPI_QuanLySinhVien.dao;
import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "student")
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
