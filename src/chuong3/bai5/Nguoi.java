package chuong3.bai5;

public class Nguoi {
    protected String hoTen;
    protected int tuoi;
    protected String diaChi;
    public Nguoi(String hoTen, int tuoi, String diaChi) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.diaChi = diaChi;
    }
    // hiển thị 
    public void hienThiThongTin() {
        System.out.println("họ tên: " + this.hoTen);
        System.out.println("tuổi: " + this.tuoi);
        System.out.println("địa chỉ: " + this.diaChi);
    }
}
