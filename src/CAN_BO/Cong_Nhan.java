/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CAN_BO;

/**
 *
 * @author ADMIN
 */
public class Cong_Nhan extends Can_Bo{
    private String bac301;

    public Cong_Nhan() {
    }

    public Cong_Nhan(String bac, String hoTen, String ngaySinh, Boolean gioiTinh, String diaChi) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.bac301 = bac;
    }

    public String getBac() {
        return bac301;
    }

    public void setBac(String bac) {
        this.bac301 = bac;
    }
    
    @Override
    public void xuatThongTin()
    {
        System.out.println("Loại cán bô: Công Nhân");
        super.xuatThongTin();
        System.out.println("Bậc: "+bac301);
    }
    
    
}
