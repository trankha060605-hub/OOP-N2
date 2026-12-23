package chuong2;
import java.util.Scanner;

public class b2 {
   
    private String hoTen;
    private String cccd;

   
    public b2() {
    }

    public b2(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

  
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap can cuoc cong dan: ");
        cccd = sc.nextLine();
    }

    public void xuat() {
        System.out.println("Ho ten: " + hoTen + " | CCCD: " + cccd);
    }


    public static void main(String[] args) {
        b2 emp = new b2();
        emp.nhap();
        emp.xuat();
    }
}

