/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TAI_LIEU;

/**
 *
 * @author ADMIN
 */
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Quan_Ly_Sach ql = new Quan_Ly_Sach();
        
        
        Scanner sc = new Scanner(System.in);
        
        while (true){
            ql.nhapThongTin();
            System.out.println("Bạn có muốn nhập tiếp không (1-2)?");
            System.out.println("1. Có");
            System.out.println("2. Không");
            int chs = sc.nextInt();
            sc.nextLine();
            if (chs == 2)
                break;
        }
        System.out.println("Nhập tài liệu cần tìm (Mã hoặc loại tài liệu)");
        String search = sc.nextLine();
        ql.searchDocumentWithTypeOrId(search);
        
        
        
    }
    
    
}
