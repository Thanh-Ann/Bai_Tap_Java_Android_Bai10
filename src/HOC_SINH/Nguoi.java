package HOC_SINH;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {

	protected String hoTen301;
	protected Date ngaySinh301;
	protected String queQuan301;

	public Nguoi() {

	}

	public Nguoi(String hoTen, Date ngaySinh, String queQuan) {
		this.hoTen301 = hoTen;
		this.ngaySinh301 = ngaySinh;
		this.queQuan301 = queQuan;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen301 = sc.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh301 = strToDate(strDate);

		System.out.print("\tNhap que quan: ");
		queQuan301 = sc.nextLine();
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
		System.out.println("\tNgay sinh: " + ngaySinh301);
		System.out.println("\tQue quan: " + queQuan301);
	}

	public String getQueQuan() {
		return queQuan301;
	}

	public Date getNgaySinh() {
		return ngaySinh301;
	}
}
