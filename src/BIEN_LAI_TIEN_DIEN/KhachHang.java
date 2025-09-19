/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BIEN_LAI_TIEN_DIEN;

/**
 *
 * @author ADMIN
 */
import java.util.Scanner;

public class KhachHang {
	// Thuoc tinh
	protected String tenChuHo301;
	protected int soNha301;
	protected String maCongTo301;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public KhachHang() {

	}

	// Ham khoi tao co doi so
	public KhachHang(String tenChuHo, int soNha, String maCongTo) {
		this.tenChuHo301 = tenChuHo;
		this.soNha301 = soNha;
		this.maCongTo301 = maCongTo;
	}

	// Ham nhap
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo301 = sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha301 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo301 = sc.nextLine();
	}

	// Hm hien thi
	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo301);
		System.out.println("\tSo nha: " + soNha301);
		System.out.println("\tMa cong to: " + maCongTo301);
	}
}
