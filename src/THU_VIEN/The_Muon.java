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
public class The_Muon {
    private String soPhieuMuon301;
    private LocalDate ngayMuon301;
    private LocalDate hanTra301;
    private String soHieuSach301;
    private Sinh_Vien sinhVien301;

    public The_Muon(String soPhieuMuon, LocalDate ngayMuon, LocalDate hanTra, 
                  String soHieuSach, Sinh_Vien sinhVien) {
        this.soPhieuMuon301 = soPhieuMuon;
        this.ngayMuon301 = ngayMuon;
        this.hanTra301 = hanTra;
        this.soHieuSach301 = soHieuSach;
        this.sinhVien301 = sinhVien;
    }

    public static The_Muon nhapTheMuon(Scanner scanner, Sinh_Vien sinhVien) {
        System.out.println("\n--- Nhap thong tin ---");
        System.out.print("So phieu muon: ");
        String soPhieu = scanner.nextLine();
        System.out.print("Ngay muon (dd-MM-yyyy): ");
        LocalDate ngayMuon = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.print("Han tra (dd-MM-yyyy): ");
        LocalDate hanTra = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.print("So hieu sach: ");
        String soHieuSach = scanner.nextLine();
        return new The_Muon(soPhieu, ngayMuon, hanTra, soHieuSach, sinhVien);
    }

    public boolean isHanTraCuoiThang(LocalDate ngayCuoiThang) {
        return hanTra301.equals(ngayCuoiThang);
    }

    public Sinh_Vien getSinhVien() {
        return sinhVien301;
    }

    public String getSoHieuSach() {
        return soHieuSach301;
    }
}
