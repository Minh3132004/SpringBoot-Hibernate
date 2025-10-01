package com.example.SpringMVC_JSP.dao;

import com.example.SpringMVC_JSP.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentDAO extends JpaRepository<Student, Integer> {
}
