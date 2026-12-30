package chuong3.bai3;

public class HinhTamGiac extends Hinh {
    private double canhDay;
    private double chieuCao;

    public HinhTamGiac() {
    }

    public HinhTamGiac(double canhDay, double chieuCao) {
        this.canhDay = canhDay;
        this.chieuCao = chieuCao;
    }

    @Override
    public double DienTich() {
        return (canhDay * chieuCao) / 2;
    }
}
