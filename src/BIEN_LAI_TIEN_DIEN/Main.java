/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BIEN_LAI_TIEN_DIEN;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
		Scanner sc_123 = new Scanner(System.in);
		QuanLy ql_123 = new QuanLy();

		ql_123.nhapThongTin(sc_123);
		ql_123.hienThiDanhSachBienLai();
		sc_123.close();
	}
}
