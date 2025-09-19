/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BIEN_LAI_TIEN_DIEN;

/**
 *
 * @author ADMIN
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class QuanLy {
	// Thuoc tinh
	private HashMap<String, Bien_Lai> danhSachBienLai;

	public QuanLy() {
		danhSachBienLai = new HashMap<String, Bien_Lai>();
	}

	public void themBienLai(Bien_Lai bl) {
		danhSachBienLai.put(bl.tenChuHo301, bl); // su dung ten chu ho lam khoa
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("Nhap so luong bien lai can quan ly: ");
		int n = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < n; i++) {
			System.out.println("Nhap thong tin bien lai thu " + (i + 1) + ":");
			Bien_Lai bl = new Bien_Lai();
			bl.nhapThongTin(sc);
			themBienLai(bl);
		}
	}

	public void hienThiDanhSachBienLai() {
		System.out.println("Danh sach bien lai:");
		for (Bien_Lai bl : danhSachBienLai.values()) {
			bl.hienThiThongTin();
			System.out.println("-------------------------");
		}
	}
}

