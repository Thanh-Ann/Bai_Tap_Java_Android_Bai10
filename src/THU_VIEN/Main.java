/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package THU_VIEN;

import java.time.LocalDate;
import java.util.*;

/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
        Quan_Ly_Thu_Vien ql = new Quan_Ly_Thu_Vien();
        List<The_Muon> danhSachTheMuon = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nhap so luong the muon can quan ly: ");
        int soLuong = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < soLuong; i++) {
            System.out.printf("\nNhap thong tin the muon thu %d:\n", i + 1);
            Sinh_Vien sv = Sinh_Vien.nhapThongTin(scanner);
            The_Muon tm = The_Muon.nhapTheMuon(scanner, sv);
            danhSachTheMuon.add(tm);
        }        
        LocalDate ngayCuoiThang = LocalDate.of(2025, 9, 30); 
        ql.inDanhSachTraSach(ngayCuoiThang);

        scanner.close();
    }
}
