package CAN_BO_GIAO_VIEN;


import java.util.Scanner;

/**
 *
 * @author Wotbl
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

		QuanLy ql111 = new QuanLy();

		ql111.nhapDanhSach(sc);

		System.out.println("Danh sach nhung can bo co luong >= 8 trieu la:");
		ql111.timKiem(8000000);

		sc.close();
	} 
}
