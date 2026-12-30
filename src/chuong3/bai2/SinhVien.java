package chuong3.bai2;

public class SinhVien extends Nguoi {
    private String nganhHoc;

    public SinhVien() {
    }

    public SinhVien(String ten, int tuoi, String nganhHoc) {
        super(ten, tuoi);
        this.nganhHoc = nganhHoc;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("nganh hoc: " + nganhHoc);
    }
}
