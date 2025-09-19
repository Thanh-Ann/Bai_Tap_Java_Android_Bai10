/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TAI_LIEU;

/**
 *
 * @author ADMIN
 */

public class Tai_Lieu {
    protected String maTaiLieu301;
    protected String tenNhaXuatBan301;
    protected int soBanPhatHanh301;

    public Tai_Lieu() {
    }
    
    
    public Tai_Lieu(String maTaiLieu, String tenNhaXuatBan, int soBanPhatHanh) {
        this.maTaiLieu301 = maTaiLieu;
        this.tenNhaXuatBan301 = tenNhaXuatBan;
        this.soBanPhatHanh301 = soBanPhatHanh;
    }
    
    public void xuatThongTin(){
        System.out.println("Mã tài liệu: "+maTaiLieu301);
        System.out.println("Tên nhà xuất bản: "+tenNhaXuatBan301);
        System.out.println("Số bản phát hành: "+soBanPhatHanh301);
    }
}
