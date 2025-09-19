/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CAN_BO;

import java.util.*;
import CAN_BO.QLCB;

/**
 *
 * @author ADMIN
 */

public class Main {
    public static void main(String[] args) {
        
        QLCB ql = new QLCB();
        
        
        
        Ky_Su ks1 = new Ky_Su("CNTT", "An", "12/09/2005", true, "Đà Nẵng");
        Ky_Su ks2 = new Ky_Su("Điện", "Quân", "xxx", true, "Đà Nẵng");
        Ky_Su ks3 = new Ky_Su("Cơ khí", "Đạt", "xxx", true, "Đà Nẵng");
        ql.listks.add(ks1);
        ql.listks.add(ks2);
        ql.listks.add(ks3);
        
        Cong_Nhan cn = new Cong_Nhan("3/4", "An", "xxx", true, "xxx");
        ql.listcn.add(cn);
        
        Nhan_Vien nv = new Nhan_Vien("Tiep khach", "Châu", "xxx", true, "xxx");
        ql.listnv.add(nv);
        
        Scanner sc = new Scanner(System.in);
        ql.Nhap();
        System.out.println("Nhập tên cần tìm: ");
        String name = sc.nextLine();
        ql.searchWithName(name);
    }
}
