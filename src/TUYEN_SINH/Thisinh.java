package TUYEN_SINH;


import java.util.Scanner;

public class Thisinh {
	// thuoc tinh
	private int soBD301;
	private String hoTen301;
	private String diaChi301;
	private String dienUuTien301;

	// phuong thuc
	// ham khoi tao khong doi so
	public Thisinh() {

	}

	// ham khoi tao co doi so
	public Thisinh(int soBD, String hoTen, String diaChi, String dienUuTien) {
		this.soBD301 = soBD;
		this.hoTen301 = hoTen;
		this.diaChi301 = diaChi;
		this.dienUuTien301 = dienUuTien;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap so bao danh: ");
		soBD301 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen301 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi301 = sc.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien301 = sc.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD301);
		System.out.println("\tHo ten: " + hoTen301);
		System.out.println("\tDia chi: " + diaChi301);
		System.out.println("\tDien uu tien: " + dienUuTien301);
	}

	// ham lay ra thong tin ve so bao danh
	public int getSoBD() {
		return soBD301;
	}
}
