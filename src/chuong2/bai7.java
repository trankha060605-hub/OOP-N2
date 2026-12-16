package chuong2;

public class bai7 {
    public static void main(String[] args) {
        //tao đối tượng
        b6SanPham sp1 = new b6SanPham();
        b6SanPham sp2 = new b6SanPham();
        System.out.println("nhap san pham 1");
        sp1.nhap();
        System.out.println(" nhap san pham 2 ");
        sp2.nhap();
        System.out.println("\n nhap san pham 1 ");
        sp1.xuat();
        System.out.println("\n nhap san pham 2  ");
        sp2.xuat();
    }
}

