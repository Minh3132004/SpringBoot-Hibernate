package com.example.TaoDuAnHibernateVaJPATrongSpringBoot.dao;

import com.example.TaoDuAnHibernateVaJPATrongSpringBoot.model.SinhVien;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional

public class SinhVienDAOImpl implements SinhVienDAO {

    @Autowired
    private EntityManager entityManager;

//    @Autowired
//    public SinhVienDAOImpl(EntityManager entityManager) {
//        this.entityManager = entityManager;
//    }

    public void insertSinhVien(SinhVien sinhVien) {
        entityManager.persist(sinhVien);
    }

    @Override
    public SinhVien findSinhVienById(int id) {
        return entityManager.find(SinhVien.class,id);
    }

    //Lý do không thể dùng *
    //JPQL hoạt động với Entity

    @Override
    public List<SinhVien> findAllSinhVien() {
        String jpql = "SELECT sv FROM SinhVien sv";
        return entityManager.createQuery(jpql,SinhVien.class).getResultList();
    }

    @Override
    public String getTenSinhVienById(int id){
        String jpql = "SELECT ten FROM SinhVien WHERE id = :id";
        return entityManager.createQuery(jpql,String.class).setParameter("id",id).getSingleResult();
    }

    @Override
    public List<SinhVien> findSinhVienByName(String ten) {
        String jpql = "SELECT sv FROM SinhVien sv WHERE sv.ten = :t";
//        TypedQuery<SinhVien> query = entityManager.createQuery(jpql,SinhVien.class);
//        query.setParameter("t",ten);
        return entityManager.createQuery(jpql,SinhVien.class).setParameter("t",ten).getResultList();
    }

    @Override
    public SinhVien updateSinhVien(SinhVien sinhVien) {
        return entityManager.merge(sinhVien);
    }

    @Override
    public int updateAllTen(String ten) {
        String jpql = "UPDATE SinhVien sv SET sv.ten = :t";
//        Query query = entityManager.createQuery(jpql);
//        query.setParameter("t",ten);
        return entityManager.createQuery(jpql).setParameter("t",ten).executeUpdate();
    }

    @Override
    public void deleteSinhVien(int id) {
        SinhVien sinhVien = entityManager.find(SinhVien.class,id);
        entityManager.remove(sinhVien);
    }

    @Override
    public void deleteSinhVienByName(String ten) {
        String jpql = "DELETE FROM SinhVien sv WHERE sv.ten = :t";
        Query query = entityManager.createQuery(jpql);
        query.setParameter("t",ten);
        query.executeUpdate();
    }
}
