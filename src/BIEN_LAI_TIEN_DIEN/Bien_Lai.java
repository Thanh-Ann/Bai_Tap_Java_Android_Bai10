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

public class Bien_Lai extends KhachHang {
	// Thuoc tinh
	private int chiSoMoi301;
	private int chiSoCu301;
	private double tien301;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public Bien_Lai() {

	}

	// Ham khoi tao co doi so
	public Bien_Lai(int chiSoMoi, int chiSoCu, double tien) {
		this.chiSoMoi301 = chiSoMoi;
		this.chiSoCu301 = chiSoCu;
		this.tien301 = tien;
	}

	public Bien_Lai(String tenChuHo, int chiSoMoi, int chiSoCu, double tien) {
		this.tenChuHo301 = tenChuHo;
		this.chiSoMoi301 = chiSoMoi;
		this.chiSoCu301 = chiSoCu;
		this.tien301 = tien;
	}

	// Ham nhap
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi301 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu301 = sc.nextInt();
		sc.nextLine();
		tien301 = (chiSoMoi301 - chiSoCu301) * 750;
	}

	// Ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi301);
		System.out.println("\tChi so cu: " + chiSoCu301);
		System.out.println("\tTien: : " + tien301);
	}
}

