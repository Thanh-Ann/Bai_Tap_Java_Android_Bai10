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
public class Quan_Ly_Sach {
    private Tai_Lieu tl301 = new Tai_Lieu();
    
    private Sach sach301;
    private Tap_Chi tapChi301;
    private Bao bao301;
    
    List <Sach> listSach = new ArrayList<>();
    List <Tap_Chi> listTapChi = new ArrayList<>();
    List <Bao> listBao = new ArrayList<>();
    public void nhapThongTin(){
        Scanner sc = new Scanner(System.in);
        
        Sach sach = new Sach("An", 10, "001", "NXB cua Ann", 123);
        Tap_Chi tapChi = new Tap_Chi(12, 2, "002", "NXB cua Ann", 2);
        Bao bao = new Bao("25/08/2025", "003", "NXB khong phai cua Ann", 2);
    

        
        listSach.add(sach);
        listTapChi.add(tapChi);
        listBao.add(bao);
        
        
        System.out.println("Nhập mã tài liệu: ");
        tl301.maTaiLieu301 = sc.nextLine();
        System.out.println("Nhập tên NXB: ");
        tl301.tenNhaXuatBan301 = sc.nextLine();
        System.out.println("Nhập số bản phát hành: ");
        tl301.soBanPhatHanh301 = sc.nextInt();
        sc.nextLine();
        System.out.println("Chọn loại tài liệu (1-3): ");
        System.out.println("1. Sách");
        System.out.println("2. Tạp chí");
        System.out.println("3. Báo");
        int chs;
        chs = sc.nextInt();
        sc.nextLine();
        switch (chs)
        {
            case 1: 
                System.out.println("Nhập tên tác giả: ");
                String tenTG;
                tenTG = sc.nextLine();
                System.out.println("Nhập số trang: ");
                int soTr;
                soTr = sc.nextInt();
                sc.nextLine();
                sach = new Sach(tenTG, soTr, tl301.maTaiLieu301, tl301.tenNhaXuatBan301, tl301.soBanPhatHanh301);
                listSach.add(sach);
                break;
            case 2: 
                System.out.println("Nhập số phát hành: ");
                int soPH;
                soPH = sc.nextInt();
                sc.nextLine();
                System.out.println("Nhập tháng phát hành: ");
                int thangPH;
                thangPH = sc.nextInt();
                sc.nextLine();
                tapChi = new Tap_Chi(soPH, thangPH, tl301.maTaiLieu301, tl301.tenNhaXuatBan301, tl301.soBanPhatHanh301);
                listTapChi.add(tapChi);
                break;
            case 3: 
                System.out.println("Nhập ngày phát hành: ");
                String ngayPH;
                ngayPH = sc.nextLine();                
                bao = new Bao(ngayPH, tl301.maTaiLieu301, tl301.tenNhaXuatBan301, tl301.soBanPhatHanh301);
                listBao.add(bao);
                break;
            default:
                System.out.println("Nhập sai!");
        }
    }
    
    public void searchDocumentWithTypeOrId(String search){
        if (search.equals("Sách"))
            for (Sach s : listSach)
                s.xuatThongTin(); 
        if (search.equals("Tạp chí") || search.equals("Tạp Chí"))
            for (Tap_Chi tc : listTapChi)
                tc.xuatThongTin();
        if (search.equals("Báo"))
            for (Bao b : listBao)
                b.xuatThongTin();
        else{
            for (Sach s : listSach)
                if (s.maTaiLieu301.equals(search))
                    s.xuatThongTin();
            for (Tap_Chi tc : listTapChi)
                if (tc.maTaiLieu301.equals(search))
                    tc.xuatThongTin();
            for (Bao b : listBao)
                if (b.maTaiLieu301.equals(search))
                    b.xuatThongTin();
        }
        
        
    }
    
}
