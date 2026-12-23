package chuong2;

import java.util.Scanner;

public class sanPham11 {
    
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    
    public sanPham11() {
    }

    public sanPham11(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    
    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("loi don gia phai > 0");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("loi so luong trg kho phai > 0 ");
        }
    }

   
    public double tinhTongGiaTriTonKho() {
        return this.donGia * this.soLuongTonKho;
    }

   
    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("so luong ban hang > 0 ");
            return;
        }

        if (soLuongBan <= this.soLuongTonKho) {
            this.soLuongTonKho -= soLuongBan;
            System.out.println("ban thanh cong " + soLuongBan + " " + this.tenSanPham + ". Tồn kho còn lại: " + this.soLuongTonKho);
        } else {
            System.out.println("het hang (khong co hang de ban)");
        }
    }

    
    public void hienThiThongTin() {
        System.out.println("Ma SP: " + maSanPham + " | Ten SP: " + tenSanPham 
                + " | Don gia: " + donGia + " | Ton kho: " + soLuongTonKho 
                + " | Tong gia tri con : " + tinhTongGiaTriTonKho());
    }
    
    public static void main(String[] args) {
        sanPham11 sp1 = new sanPham11("SP01", "ban phim co", 1200000, 10);
        sp1.hienThiThongTin();
        System.out.println("thu kiem tra dieu kien");
        sp1.setDonGia(-50000);
        sp1.setSoLuongTonKho(-3);
        System.out.println("thu chuc nang ban hang");
        sp1.banHang(4);
        sp1.hienThiThongTin();
        sp1.banHang(8);
    }
}

