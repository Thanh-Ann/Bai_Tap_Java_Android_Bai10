/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CAN_BO;

/**
 *
 * @author ADMIN
 */
public class Nhan_Vien extends Can_Bo{
    private String congViec301;

    public Nhan_Vien() {
    }

    public Nhan_Vien(String congViec, String hoTen, String ngaySinh, Boolean gioiTinh, String diaChi) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.congViec301 = congViec;
    }



    public String getCongViec() {
        return congViec301;
    }

    public void setCongViec(String congViec) {
        this.congViec301 = congViec;
    }
    
    @Override
    public void xuatThongTin()
    {
        System.out.println("Loại cán bô: Nhân Viên");
        super.xuatThongTin();
        System.out.println("Công việc: "+congViec301);
    }
}
