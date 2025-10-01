package com.example.TaoDuAnHibernateVaJPATrongSpringBoot.model;

import jakarta.persistence.*;

@Entity
@Table(name = "sinhvien")
public class SinhVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Tu dong tang
    private int id;

    @Column(name = "ho_dem",length = 45)
    private String ho_dem;

    @Column(name = "ten",length = 45,nullable = false)
    private String ten;

    private String email;



    public SinhVien(String ho_dem, String ten, String email) {
        this.ho_dem = ho_dem;
        this.ten = ten;
        this.email = email;
    }

    public SinhVien(int id, String ho_dem, String ten, String email) {
        this.id = id;
        this.ho_dem = ho_dem;
        this.ten = ten;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHo_dem() {
        return ho_dem;
    }

    public void setHo_dem(String ho_dem) {
        this.ho_dem = ho_dem;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public SinhVien() {
    }

    @Override
    public String toString() {
        return "SinhVien{" +
                "id=" + id +
                ", ho_dem='" + ho_dem + '\'' +
                ", ten='" + ten + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
