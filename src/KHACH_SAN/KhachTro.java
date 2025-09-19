package KHACH_SAN;

import java.util.Scanner;

public class KhachTro extends Nguoi {

	private int soNgayTro301;
	private String loaiPhong301;
	private double giaPhong301;

	public KhachTro() {

	}


	public KhachTro(String hoTen, int CMND, int soNgayTro, String loaiPhong, double giaPhong) {
		this.hoTen301 = hoTen;
		this.CMND301 = CMND;
		this.soNgayTro301 = soNgayTro;
		this.loaiPhong301 = loaiPhong;
		this.giaPhong301 = giaPhong;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so ngay tro: ");
		soNgayTro301 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong301 = sc.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong301 = sc.nextDouble();
		sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo ngay tro: " + soNgayTro301);
		System.out.println("\tLoai phong: " + loaiPhong301);
		System.out.println("\tGia phong: " + giaPhong301);
	}

	public int getSoNgayTro() {
		return soNgayTro301;
	}

	public double getGiaPhong() {
		return giaPhong301;
	}
}
