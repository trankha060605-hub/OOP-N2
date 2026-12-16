package chuong2;

import java.util.Scanner;

public class b5HCN {
    // Khai bao 
    private int Dai;
    private int Rong;

    //  khoi tao / Constructor
    // Constructor khong tham so
    public b5HCN() {
        this.Dai = 0;
        this.Rong = 0;
    }

    // Constructor co 2 tham so
    public b5HCN(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    // Getter / Setter
    public int getDai() {
        return Dai;
    }

    public void setDai(int dai) {
        this.Dai = dai;
    }

    public int getRong() {
        return Rong;
    }

    public void setRong(int rong) {
        this.Rong = rong;
    }

    // Cac phw thuc xu ly
    public void nhap_hcn() {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap chieu dai: ");
        this.Dai = sc.nextInt();
        System.out.print("nhap chieu rong: ");
        this.Rong = sc.nextInt();

    }

    public int dien_tich() {
        return this.Dai * this.Rong;
    }

    public void check_hv() {
        if (this.Dai == this.Rong) {
            System.out.println(" hinh vuong");
        } else {
            System.out.println(" hinh chu nhat");
        }
    }

    // Ham main
    public static void main(String[] args) {
        // Tao doi tuong bang constructor md nhap tu ban phim
        b5HCN h1 = new b5HCN();
        h1.nhap_hcn();
        System.out.println("Dien tich HCN 1: " + h1.dien_tich());
        h1.check_hv();
        System.out.println("Dien tich HCN");
        // Tao doi tuong bang constructor co tham so
        b5HCN h2 = new b5HCN(5, 5);
        System.out.println("Dien tich HCN 2: " + h2.dien_tich());
        h2.check_hv();
    }
}
