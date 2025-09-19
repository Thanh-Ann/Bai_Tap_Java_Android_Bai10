/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TAI_LIEU;

/**
 *
 * @author ADMIN
 */
public class Sach extends Tai_Lieu{
    private String tenTacGia301;
    private int soTrang301;

    public Sach() {
    }

    public Sach(String tenTacGia, int soTrang, String maTaiLieu, String tenNhaXuatBan, int soBanPhatHanh) {
        super(maTaiLieu, tenNhaXuatBan, soBanPhatHanh);
        this.tenTacGia301 = tenTacGia;
        this.soTrang301 = soTrang;
    }

    public String getTenTacGia() {
        return tenTacGia301;
    }

    public int getSoTrang() {
        return soTrang301;
    }

    public void setTenTacGia(String tenTacGia) {
        this.tenTacGia301 = tenTacGia;
    }

    public void setSoTrang(int soTrang) {
        this.soTrang301 = soTrang;
    }
    
    @Override
    public void xuatThongTin(){
        System.out.println("Loại tài liệu: Sách");
        super.xuatThongTin();
        System.out.println("Tên tác giả: "+tenTacGia301);
        System.out.println("Số trang: "+soTrang301);
        System.out.println("------------------------------------");
    }
    
}
