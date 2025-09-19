package TUYEN_SINH;


import java.util.Scanner;

public class KhoiA extends Thisinh {
	
	private String mon1_301;
	private String mon2_301;
	private String mon3_301;

	public KhoiA() {

	}

	public KhoiA(String mon1, String mon2, String mon3) {
		this.mon1_301 = mon1;
		this.mon2_301 = mon2;
		this.mon3_301 = mon3;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap mon 1: ");
		mon1_301 = sc.nextLine();
		System.out.print("\tNhap mon 2: ");
		mon2_301 = sc.nextLine();
		System.out.print("\tNhap mon 3: ");
		mon3_301 = sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tTo hop mon thi: " + mon1_301 + " - " + mon2_301 + " - " + mon3_301);
	}
}
