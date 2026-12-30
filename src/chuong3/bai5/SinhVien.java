package chuong3.bai5;

public class SinhVien extends Nguoi {
    private String maSV;
    private double DTB;
    public SinhVien(String hoTen, int tuoi, String diaChi, String maSV, double DTB) {
        super(hoTen, tuoi, diaChi);
        this.maSV = maSV;
        this.DTB = DTB;
    }
    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("mã sinh viên: " + this.maSV);
        System.out.println("điểm trung bình: " + this.DTB);
    }
}
