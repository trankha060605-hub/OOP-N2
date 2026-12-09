package chuong2;

/*public class sinhvien {
    // Thuoc tinh
    int maSV;
    String hoTen;

    // Constructor khong tham so
    public sinhvien() {
        this.maSV = 0;
        this.hoTen = "null";
    }

    // Constructor co tham so
    public sinhvien(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    // Phuong thuc hien thi
    void hienthi() {
        System.out.println("Ma SV: " + this.maSV + ", Ho ten: " + this.hoTen);
    }

    // Ham main
    public static void main(String[] args) {
        // Tao doi tuong bang constructor co tham so
        sinhvien m1 = new sinhvien(501260124, "Từ Kim Bảo Châu");
        m1.hienthi();

        // Tao doi tuong bang constructor ko tham so
        sinhvien m2 = new sinhvien();
        m2.maSV = 501260124;
        m2.hoTen = "Từ Kim Bảo Châu";
        m2.hienthi();
    }
}*/
/*package chuong2;

import java.util.Scanner;

public class Main {
    // Khai bao thuoc tinh
    int maSV;
    String hoTen;

    // Constructor khong tham so
    public Main() {
        this.maSV = 501260124;
        this.hoTen = "Từ Kim Bảo Châu";
    }

    // Constructor co tham so
    public Main(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    void hienthi() {
        System.out.println("Ma sinh vien: " + this.maSV + "\nHo ten: " + this.hoTen);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main m1 = new Main();
        System.out.println(" Thông tin m1 (mac dinh) ");
        m1.hienthi();

        System.out.println("\n nhập thông tin cho m2 ");
        System.out.print("Nhập mã sinh viên: ");
        int m2 = sc.nextInt();

        sc.nextLine();

        System.out.print("Nhập họ tên: ");
        String ten = sc.nextLine();

        Main m3 = new Main(m2, ten);

        System.out.println("\n Thông tin m3 vừa nhập ");
        m3.hienthi();

        sc.close();
    }
}
*/
/*package chuong2;
import java.util.Scanner;

public class bai3 {
    // Khai báo thuộc tính
    int x;
    int y;
    //  Constructor 
    public bai3(int x, int y) {
        this.x = x;
        this.y = y;
    }
    //  Phương thức tính tổng 2 số
    public int tinhTong() {
        return this.x + this.y;
    }
    //  Hàm main nhập dữ liệu, tính tổng và in kết quả
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap gia tri x: ");
        int x = sc.nextInt();
        System.out.print("Nhap gia tri y: ");
        int y = sc.nextInt();

        // Khởi tạo đối tượng 
        bai3 pt = new bai3(x, y);

        // Tính tổng và in ra màn hình console
        int tong = pt.tinhTong();
        System.out.println("Tong 2 so la: " + tong);

        sc.close();
    }
}
*/
import java.util.Scanner;

public class Employee {
    // Khai báo thuộc tính
    String hoTen;
    String cccd;

    //  Constructor ko tham số 
    public Employee() {
        this.hoTen = "";
        this.cccd = "";
    }
    // Constructor có tham số
    public Employee(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }
    //  Phương thức nhập thông tin từ bàn phím
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap can cuoc cong dan: ");
        this.cccd = sc.nextLine();
    }
    //  Phương thức xuất thông tin ra màn hình
    public void xuat() {
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("Can cuoc cong dan: " + this.cccd);
    }
    // Hàm main để chạy kiểm tra chương trình
    public static void main(String[] args) {
        Employee emp = new Employee();
        
        System.out.println(" NHAP THONG TIN NHAN VIEN ");
        emp.nhap();
        System.out.println("\n THONG TIN VUA NHAP ");
        emp.xuat();
    }
}

