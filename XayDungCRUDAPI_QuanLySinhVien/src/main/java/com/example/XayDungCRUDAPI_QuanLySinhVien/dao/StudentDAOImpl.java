package com.example.XayDungCRUDAPI_QuanLySinhVien.dao;

import com.example.XayDungCRUDAPI_QuanLySinhVien.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Transactional
public class StudentDAOImpl implements StudentDAO {

    private EntityManager entityManager;

    @Autowired
    public StudentDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Student create(Student student) {
         entityManager.persist(student);
         return student;
    }

    @Override
    public List<Student> getAllStudents() {
        String jpql = "select s from Student s ";
        return entityManager.createQuery(jpql, Student.class).getResultList();
    }

    @Override
    public Student getStudentById(int id) {
        return entityManager.find(Student.class, id);
    }

    @Override
    public Student update(Student student) {
        return entityManager.merge(student);
    }

    @Override
    public void delete(int id) {
        entityManager.remove(entityManager.find(Student.class, id));
    }
}
