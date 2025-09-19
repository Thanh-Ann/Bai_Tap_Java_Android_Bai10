package CAN_BO_GIAO_VIEN;



import java.util.Scanner;

public class CBGV extends Nguoi {
	// thuoc tinh
	private double luongCung301;
	private double thuong301;
	private double phat301;
	private double luongThucLinh301;

	// phuong thuc
	// ham khoi tao khong doi so
	public CBGV() {

	}

	// ham nhap
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap luong cung: ");
		luongCung301 = sc.nextDouble();
		sc.nextLine();

		System.out.print("\tNhap thuong: ");
		thuong301 = sc.nextDouble();
		sc.nextLine();

		System.out.print("\tNhap phat: ");
		phat301 = sc.nextDouble();
		sc.nextLine();

		// tinh luong
		luongThucLinh301 = luongCung301 + thuong301 - phat301;
	}

	// ham hien thi thong tin
	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tLuong cung: " + luongCung301);
		System.out.println("\tThuong: " + thuong301);
		System.out.println("\tPhat: " + phat301);
		System.out.println("\tLuong thuc linh: " + luongThucLinh301);
	}

	// ham lay ra thong tin ve luong thuc linh
	public double getLuongThucLinh() {
		return luongThucLinh301;
	}
}
