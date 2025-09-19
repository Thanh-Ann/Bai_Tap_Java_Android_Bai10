/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CAN_BO;

/**
 *
 * @author ADMIN
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class QLCB{
    private Can_Bo cb301 = new Can_Bo();
    private Ky_Su ks301;
    private Cong_Nhan cn301;
    private Nhan_Vien nv301;
    
    List<Ky_Su> listks = new ArrayList<>();
    List<Nhan_Vien> listnv = new ArrayList<>();
    List<Cong_Nhan> listcn = new ArrayList<>();
    
    private String x;
    
    Scanner sc = new Scanner(System.in);
    
    public void Nhap(){
        System.out.println("Nhap ho ten: ");
        cb301.hoTen301 = sc.nextLine();
        System.out.println("Nhap ngay sinh: ");
        cb301.ngaySinh301 = sc.nextLine();
        System.out.println("Nhap gioi tinh: ");
        cb301.gioiTinh301 = sc.nextBoolean();
        sc.nextLine();
        System.out.println("Nhap dia chi: ");
        cb301.diaChi301 = sc.nextLine();
        
        System.out.println("Chon loai can bo (1-3): ");
        System.out.println("1. Ky su");
        System.out.println("2. Cong nhan");
        System.out.println("3. Nhan vien");
        int chs = sc.nextInt();
        sc.nextLine();
        switch (chs){
            case 1:
                System.out.println("Nhap nganh dao tao cua ky su: ");
                x = sc.nextLine();
                ks301 = new Ky_Su(x, cb301.hoTen301, cb301.ngaySinh301, cb301.gioiTinh301, cb301.diaChi301);
                listks.add(ks301);
                break;
            case 2:
                System.out.println("Nhap bac cua cong nhan: ");
                x = sc.nextLine();
                cn301 = new Cong_Nhan(x, cb301.hoTen301, cb301.ngaySinh301, cb301.gioiTinh301, cb301.diaChi301);
                listcn.add(cn301);
                break;
            case 3:
                System.out.println("Nhap cong viec cua nhan vien: ");
                x = sc.nextLine();
                nv301 = new Nhan_Vien(x, cb301.hoTen301, cb301.ngaySinh301, cb301.gioiTinh301, cb301.diaChi301);
                listnv.add(nv301);
                break;
            default: 
                System.out.println("Nhap sai!");
        }   
    }
    
    public void searchWithName(String name){
        for (Ky_Su ksu : listks)
            if (ksu.hoTen301.equals(name))
                ksu.xuatThongTin();
        for (Cong_Nhan cnhan : listcn)
            if (cnhan.hoTen301.equals(name))
                cnhan.xuatThongTin();
        for (Nhan_Vien nvien : listnv)
            if (nvien.hoTen301.equals(name))
                nvien.xuatThongTin();
    }       
                
}
