package chuong2;

import java.util.Scanner;

public class bai4 {
    // Khai bao thuoc tinh
    private String ten;
    private double diemToan;
    private double diemHoa;

    // Tao ham tao / Constructor
    public bai4(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    // Getter / Setter
    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getDiemToan() {
        return diemToan;
    }

    public void setDiemToan(double diemToan) {
        if (diemToan < 0 || diemToan > 10) {
            System.out.println("diem chi tu 0 den 10");
        } else {
            this.diemToan = diemToan;
        }
    }

    public double getDiemHoa() {
        return diemHoa;
    }

    public void setDiemHoa(double diemHoa) {
        if (diemHoa < 0 || diemHoa > 10) {
            System.out.println("diem chi tu 0 den 10");
        } else {
            this.diemHoa = diemHoa;
        }
    }

    // Phw thuc tih dtb
    public double tinhDiemTrungBinh() {
        return (diemToan + diemHoa) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap ten sinh vien: ");
        String ten = sc.nextLine();
        System.out.print("nhap diem Toan: ");
        double toan = sc.nextDouble();
        System.out.print("nhap diem Hoa: ");
        double hoa = sc.nextDouble();

        // Tao doi tuong sv = constructor 3 tham so
        bai4 sv = new bai4(ten, toan, hoa);

        // In diem trung binh ra
        System.out.println("Sinh vien: " + sv.getTen());
        System.out.println("Diem trung binh: " + sv.tinhDiemTrungBinh());
    }
}
