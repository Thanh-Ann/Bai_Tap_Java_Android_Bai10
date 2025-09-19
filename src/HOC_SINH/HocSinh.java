package HOC_SINH;

import java.util.Scanner;

public class HocSinh extends Nguoi {

	private String lop301;
	private String khoHoc301;
	private String kyHoc301;

	public HocSinh() {

	}

	public HocSinh(String hoTen, String lop, String khoaHoc, String kyHoc) {
		this.hoTen301 = hoTen;
		this.lop301 = lop;
		this.khoHoc301 = khoaHoc;
		this.kyHoc301 = kyHoc;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap lop: ");
		lop301 = sc.nextLine();

		System.out.print("\tNhap khoa hoc: ");
		khoHoc301 = sc.nextLine();

		System.out.print("\tNhap ky hoc: ");
		kyHoc301 = sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tLop: " + lop301);
		System.out.println("\tKhoa hoc: " + khoHoc301);
		System.out.println("\tKy hoc: " + kyHoc301);
	}

	public String getLop() {
		return lop301;
	}
}
