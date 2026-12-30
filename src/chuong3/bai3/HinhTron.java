package chuong3.bai3;

public class HinhTron extends Hinh {
    private double banKinh;

    public HinhTron() {
    }

    public HinhTron(double banKinh) {
        this.banKinh = banKinh;
    }

    @Override
    public double DienTich() {
        return Math.PI * banKinh * banKinh;
    }
}
