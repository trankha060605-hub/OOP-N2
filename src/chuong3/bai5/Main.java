package chuong3.bai5;

public class Main {
    public static void main(String[] args) {
        SinhVien sv = new SinhVien("Tu Kim Bao Chau", 18, "TP. Hồ Chí Minh", "501260124", 8.5);
        System.out.println("thong tin sinh vien");
        sv.hienThiThongTin();
        GiangVien gv = new GiangVien("Sieu Nhan", 35, "TP. Hồ Chí Minh", "Lập trình hướng đối tượng", 15000000);
        System.out.println("\n thong tin giang vien ");
        gv.hienThiThongTin();
    }
}

