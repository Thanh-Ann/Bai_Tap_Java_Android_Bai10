/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TAI_LIEU;

/**
 *
 * @author ADMIN
 */
public class Tap_Chi extends Tai_Lieu{
    private int soPhatHanh301;
    private int thangPhatHanh301;

    public Tap_Chi() {
    }

    public Tap_Chi(int soPhatHanh, int thangPhatHanh, String maTaiLieu, String tenNhaXuatBan, int soBanPhatHanh) {
        super(maTaiLieu, tenNhaXuatBan, soBanPhatHanh);
        this.soPhatHanh301 = soPhatHanh;
        this.thangPhatHanh301 = thangPhatHanh;
    }

    public int getSoPhatHanh() {
        return soPhatHanh301;
    }

    public int getThangPhatHanh() {
        return thangPhatHanh301;
    }

    public void setSoPhatHanh(int soPhatHanh) {
        this.soPhatHanh301 = soPhatHanh;
    }

    public void setThangPhatHanh(int thangPhatHanh) {
        this.thangPhatHanh301 = thangPhatHanh;
    }
    
    @Override
    public void xuatThongTin(){
        System.out.println("Loại tài liệu: Tạp Chí");
        super.xuatThongTin();
        System.out.println("Số phát hành: "+soPhatHanh301);
        System.out.println("Tháng phát hành: "+thangPhatHanh301);
        System.out.println("------------------------------------");
    }
}
