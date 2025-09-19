/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package THU_VIEN;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Sinh_Vien {
    protected String hoTen301;
    protected String maSV301;
    private LocalDate ngaySinh301;
    protected String lop301;

    public Sinh_Vien() {
    }

    public Sinh_Vien(String hoTen, String maSV, LocalDate ngaySinh, String lop) {
        this.hoTen301 = hoTen;
        this.maSV301 = maSV;
        this.ngaySinh301 = ngaySinh;
        this.lop301 = lop;
    }
    
    public static Sinh_Vien nhapThongTin(Scanner scanner) {
        System.out.println("\n--- Nhap thong tin sinh vien ---");
        System.out.print("Ho ten: ");
        String hoTen = scanner.nextLine();
        System.out.print("Ma sinh vien: ");
        String msv = scanner.nextLine();
        System.out.print("Ngay sinh (dd-MM-yyyy): ");
        LocalDate ngaySinh = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.print("Lop: ");
        String lop = scanner.nextLine();
        return new Sinh_Vien(hoTen, msv, ngaySinh, lop);
    }
    
    public void hienThi() {
        System.out.printf("Ho ten: %s, MSV: %s, Ngay sinh: %s, Lop: %s%n", 
            hoTen301, maSV301, ngaySinh301, lop301);
    } 
    
    public String getHoTen() {
        return hoTen301;
    }

    public void setHoTen(String hoTen) {
        this.hoTen301 = hoTen;
    }

    public String getMaSV() {
        return maSV301;
    }

    public void setMaSV(String maSV) {
        this.maSV301 = maSV;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh301;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh301 = ngaySinh;
    }

    public String getLop() {
        return lop301;
    }

    public void setLop(String lop) {
        this.lop301 = lop;
    }
    
    
            
}
