package chuong2;

import java.util.Scanner;

public class b8SanPham {
    // Khai bao thuoc tinh
    private String tenSp;
    private double donGia;
    private double giamGia;

    
    public b8SanPham() {
    }

   
    public b8SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

   
    public b8SanPham(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    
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

    
    private double getThueNhapKhau() {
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

   
    public static void main(String[] args) {
       
        b8SanPham sp1 = new b8SanPham("laptop", 15000000, 1000000);
        b8SanPham sp2 = new b8SanPham("chuot ", 500000);
        System.out.println("san pham co giam gia");
        sp1.xuat();
        System.out.println("\n san pham khong co giam gia");
        sp2.xuat();
        System.out.println("\nNHAP THONG TIN SAN PHAM ");
        sp1.nhap();
        sp1.xuat();
        
    }
}
