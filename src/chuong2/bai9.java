package chuong2;

import java.util.Scanner;

public class bai9 {
    //  Khai bao 
    private String tenSp;
    private double donGia;
    private double giamGia;

    //  Cac ham tao / Constructor
    public bai9() {
    }

    public bai9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public bai9(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // getter / setter 
    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            System.out.println("đơn giá ko dc < 0");
        } else {
            this.donGia = donGia;
        }
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        if (giamGia < 0) {
            System.out.println("giảm giá ko < 0");
        } else {
            this.giamGia = giamGia;
        }
    }

    //  Cac phuong thuc xu ly
    private double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhập tên sản phẩm: ");
        setTenSp(sc.nextLine());
        System.out.print("nhập đơn giá: ");
        setDonGia(sc.nextDouble());
        System.out.print("nhập giảm giá: ");
        setGiamGia(sc.nextDouble());
    }

    public void xuat() {
        System.out.println("Tên sản phẩm: " + getTenSp());
        System.out.println("Đơn giá: " + getDonGia());
        System.out.println("Giám giá: " + getGiamGia());
        System.out.println("Thuế nhập khẩu: " + getThueNhapKhau());
    }

    //  Ham main kiem tra 
    public static void main(String[] args) {
        bai9 sp = new bai9();
        sp.setTenSp("ban phim ");
        sp.setDonGia(1200000);
        sp.setGiamGia(150000);

        System.out.println("thông tin sản phẩm");
        sp.xuat();
        System.out.println("nhap thong tin");
        sp.nhap();
        sp.xuat();
        
    }
}

