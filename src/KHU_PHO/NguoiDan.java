package KHU_PHO;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class NguoiDan {

	private String hoTen301;
	private Date ngaySinh301;
	private String ngheNghiep301;

	public NguoiDan() {

	}

	public NguoiDan(String hoTen, Date ngaySinh, String ngheNghiep) {
		this.hoTen301 = hoTen;
		this.ngaySinh301 = ngaySinh;
		this.ngheNghiep301 = ngheNghiep;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen301 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh301 = strToDate(strDate);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep301 = sc.nextLine();
	}

	private Date strToDate(String strDate) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen301);
		System.out.println("\tNgay sinh: " + dateToString(ngaySinh301));
		System.out.println("\tNghe nghiep: " + ngheNghiep301);
	}

	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		String strDate = sdf.format(date);

		return strDate;
	}

	public Date getNgaySinh() {
		return ngaySinh301;
	}
}
