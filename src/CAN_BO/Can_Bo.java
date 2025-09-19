/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CAN_BO;

/**
 *
 * @author ADMIN
 */
import java.util.Scanner;
public class Can_Bo {
    protected String hoTen301;
    protected String ngaySinh301;
    protected Boolean gioiTinh301;
    protected String diaChi301;

    //Constructor
    public Can_Bo() {
    }

    public Can_Bo(String hoTen, String ngaySinh, Boolean gioiTinh, String diaChi) {
        this.hoTen301 = hoTen;
        this.ngaySinh301 = ngaySinh;
        this.gioiTinh301 = gioiTinh;
        this.diaChi301 = diaChi;
    }
    
    
    public void xuatThongTin(){
        System.out.println("Họ tên: "+hoTen301);
        System.out.println("Ngày sinh: "+ngaySinh301);
        
        String x;
        if(gioiTinh301)
            x = "Nam";
        else
            x = "Nữ";
            
        System.out.println("Giới tính: "+x);
        System.out.println("Địa chỉ: "+diaChi301);
    }
    
}
