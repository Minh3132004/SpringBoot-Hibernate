package com.example.TaoDuAnHibernateVaJPATrongSpringBoot.common;

import com.example.TaoDuAnHibernateVaJPATrongSpringBoot.dao.SinhVienDAOImpl;
import com.example.TaoDuAnHibernateVaJPATrongSpringBoot.model.SinhVien;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;

@Configuration
public class MyConfiguration {

    private SinhVienDAOImpl sinhVienDAOImpl;

    @Autowired
    public MyConfiguration(SinhVienDAOImpl sinhVienDAOImpl) {
        this.sinhVienDAOImpl = sinhVienDAOImpl;
    }

    @PostConstruct
    public void init(){
        System.out.println("Gia tri cua sinhVienDAOImpl la : "+sinhVienDAOImpl+"");
    }

    @Bean
    public CommandLineRunner getCommandLineRunner() {
        return runner -> {
            while(true){
                printMenu();
                Scanner scanner = new Scanner(System.in);
                int choice = scanner.nextInt();
                scanner.nextLine();
                if(choice == 1){
                    System.out.println("Nhap vao ho dem : ");
                    String hoDem = scanner.nextLine();
                    System.out.println("Nhap vao ten : ");
                    String ten = scanner.nextLine();
                    System.out.println("Nhap vao email : ");
                    String email = scanner.nextLine();

                    SinhVien sv = new SinhVien(hoDem,ten,email);

                    sinhVienDAOImpl.insertSinhVien(sv);
                }
                if(choice == 2){
                    System.out.println("Nhap vao id : ");
                    int id = scanner.nextInt();
                    SinhVien sv = sinhVienDAOImpl.findSinhVienById(id);
                    if(sv != null){
                        System.out.println(sv);
                    }else{
                        System.out.println("Khong tim thay sinh vien co id "+id);
                    }
                }
                if ( choice == 3){
                    for(SinhVien sv : sinhVienDAOImpl.findAllSinhVien()){
                        System.out.println(sv);
                    }
                }
                if (choice == 4){
                    System.out.println("Nhap vao ten : ");
                    String ten = scanner.nextLine();
                    if(sinhVienDAOImpl.findSinhVienByName(ten).size() != 0) {
                        for (SinhVien sv : sinhVienDAOImpl.findSinhVienByName(ten)) {
                            System.out.println(sv);
                        }
                    }
                    else{
                        System.out.println("Khong tim thay sinh vien co ten "+ten);
                    }
                }
                if (choice == 5){
                    System.out.println("Nhap vao id : ");
                    int id = scanner.nextInt();
                    String ten = sinhVienDAOImpl.getTenSinhVienById(id);
                    System.out.println("Ten sinh vien co id "+id+" la : "+ten);
                }
                if (choice == 6){
                    System.out.println("Nhap vao id : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Nhap vao ho dem : ");
                    String hoDem = scanner.nextLine();
                    System.out.println("Nhap vao ten : ");
                    String ten = scanner.nextLine();
                    System.out.println("Nhap vao email : ");
                    String email = scanner.nextLine();
                    SinhVien sv = sinhVienDAOImpl.findSinhVienById(id);
                    if(sv != null){
                    sinhVienDAOImpl.updateSinhVien(new SinhVien(id,hoDem,ten,email));
                    }
                    else {
                        System.out.println("Khong tim thay sinh vien co id " + id);
                    }
                }
                if (choice == 7){
                    System.out.println("Nhap vao ten de cap nhat : ");
                    String ten = scanner.nextLine();
                    sinhVienDAOImpl.updateAllTen(ten);
                }
                if (choice == 8){
                    System.out.println("Nhap vao id : ");
                    int id = scanner.nextInt();
                    SinhVien sv = sinhVienDAOImpl.findSinhVienById(id);
                    if(sv != null){
                        sinhVienDAOImpl.deleteSinhVien(id);
                    }
                    else {
                        System.out.println("Khong tim thay sinh vien co id " + id);
                    }
                }
                if (choice == 9){
                    System.out.println("Nhap vao ten : ");
                    String ten = scanner.nextLine();
                    sinhVienDAOImpl.deleteSinhVienByName(ten);
                }
            }
        };
    }

    public void printMenu(){

        System.out.println("Menu : \n" +
                "1 Them sinh vien\n"+
                "2 Tim sinh vien\n"+
                "3 In ra tat ca sinh vien\n"+
                "4 Lay tat ca sinh vien theo ten\n"+
                "5 Lay ten sinh vien theo id\n"+
                "6 Update sinh vien theo id\n"+
                "7 Update toan bo ten cua sinh vien\n"+
                "8 Xoa sinh vien theo id\n"+
                "9 Xoa sinh vien theo ten\n"+
                "Lua chon : "
                );
    }

}
