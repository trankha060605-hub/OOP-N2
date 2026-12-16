package chuong2;

import java.util.Scanner;

public class b6SanPham {
    // Khai bao 
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Tao ham tao  Constructor
    public b6SanPham() {
    }

    public b6SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Getter / Setter
    public String getTenSp() {
        return tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Cac phuong thuc xu ly theo so do UML
    public double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap ten san pham: ");
        this.tenSp = sc.nextLine();
        System.out.print("nhap don gia: ");
        this.donGia = sc.nextDouble();
        System.out.print("nhap giam gia: ");
        this.giamGia = sc.nextDouble();
    }

    public void xuat() {
        System.out.println("ten san pham: " + this.tenSp);
        System.out.println("don gia: " + this.donGia);
        System.out.println("giam gia: " + this.giamGia);
        System.out.println("thue nhap khau: " + getThueNhapKhau());
    }

    // Ham main
    public static void main(String[] args) {
        b6SanPham sp = new b6SanPham();
        sp.nhap();
        System.out.println("thong tin san pham");
        sp.xuat();
    }
}
