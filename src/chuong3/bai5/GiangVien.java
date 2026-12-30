package chuong3.bai5;

public class GiangVien extends Nguoi {
    
    private String monGiangDay;
    private double mucLuong;
    public GiangVien(String hoTen, int tuoi, String diaChi, String monGiangDay, double mucLuong) {
        super(hoTen, tuoi, diaChi);
        this.monGiangDay = monGiangDay;
        this.mucLuong = mucLuong;
    }
    // ghi đè phw thuc de hiện thôg tin
    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("môn giảng dạy: " + this.monGiangDay);
        System.out.println("mức lương: " + this.mucLuong);
    }
}
