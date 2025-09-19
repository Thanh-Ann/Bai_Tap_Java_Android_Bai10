/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TAI_LIEU;

/**
 *
 * @author ADMIN
 */
public class Bao extends Tai_Lieu{
    private String ngayPhatHanh301;

    public Bao() {
    }

    public Bao(String ngayPhatHanh301, String maTaiLieu, String tenNhaXuatBan, int soBanPhatHanh) {
        super(maTaiLieu, tenNhaXuatBan, soBanPhatHanh);
        this.ngayPhatHanh301 = ngayPhatHanh301;
    }

    public String getngayPhatHanh301() {
        return ngayPhatHanh301;
    }

    public void setngayPhatHanh301(String ngayPhatHanh301) {
        this.ngayPhatHanh301 = ngayPhatHanh301;
    }
    
    @Override
    public void xuatThongTin(){
        System.out.println("Loại tài liệu: Báo");
        super.xuatThongTin();
        System.out.println("Ngày phát hành: "+ngayPhatHanh301);
        System.out.println("------------------------------------");
    }
}
