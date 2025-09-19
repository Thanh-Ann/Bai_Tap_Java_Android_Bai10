/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CAN_BO;

/**
 *
 * @author ADMIN
 */
public class Ky_Su extends Can_Bo{
    private String nganhDaoTao301;

    public Ky_Su() {
        
    }

    public Ky_Su(String nganhDaoTao, String hoTen, String ngaySinh, Boolean gioiTinh, String diaChi) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.nganhDaoTao301 = nganhDaoTao;
    }

    public String getNganhDaoTao() {
        return nganhDaoTao301;
    }

    public void setNganhDaoTao(String nganhDaoTao) {
        this.nganhDaoTao301 = nganhDaoTao;
    }

    
    @Override
    public void xuatThongTin()
    {
        System.out.println("Loại cán bô: Kỹ Sư");
        super.xuatThongTin();
        System.out.println("Ngành đào tạo: "+nganhDaoTao301);
    }
    
    
}
