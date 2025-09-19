package CAN_BO_GIAO_VIEN;



import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	protected String hoTen301;
	protected String ngaySinh301;
	protected String queQuan301;

	// phuong thuc
	// ham khoi tao khong so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen, String ngaySinh, String queQuan) {
		this.hoTen301 = hoTen;
		this.ngaySinh301 = ngaySinh;
		this.queQuan301 = queQuan;
	}

	// ham nhap thong tin
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen301 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh301 = sc.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan301 = sc.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen301);
		System.out.println("\tNgay sinh: " + ngaySinh301);
		System.out.println("\tQue quan: " + queQuan301);
	}
}
