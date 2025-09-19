/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package THU_VIEN;

import java.time.LocalDate;

/**
 *
 * @author ADMIN
 */
import java.util.*;
public class Quan_Ly_Thu_Vien {
    private List<The_Muon> danhSachTheMuon = new ArrayList<>();

    public Quan_Ly_Thu_Vien() {
    }
    
    
    
    public void inDanhSachTraSach(LocalDate ngayCuoiThang) {
        System.out.println("\n--- Danh sach sinh vien can tra sach vao " + ngayCuoiThang + " ---");
        boolean found = false;
        for (The_Muon tm : danhSachTheMuon) {
            if (tm.isHanTraCuoiThang(ngayCuoiThang)) {
                found = true;
                System.out.println("Sinh vien:");
                tm.getSinhVien().hienThi();
                System.out.println("Sach muon: " + tm.getSoHieuSach());
                System.out.println("------------------------");
            }
        }
        if (!found) {
            System.out.println("Khong co sinh vien nao can tra sach.");
        }
    }
    
}
