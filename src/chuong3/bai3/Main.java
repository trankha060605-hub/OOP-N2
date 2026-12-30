package chuong3.bai3;

public class Main {
    public static void main(String[] args) {
        HinhTron ht = new HinhTron(4.0);
        HinhTamGiac htg = new HinhTamGiac(15.0, 7.0);

        System.out.println("dien tich hinh tron: " + ht.DienTich());
        System.out.println("dien tich hinh tam giac: " + htg.DienTich());
    }
}
