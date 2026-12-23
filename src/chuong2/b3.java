package chuong2;

import java.util.Scanner;

public class b3 {
    
    private int x;
    private int y;

    
    public b3(int x, int y) {
        this.x = x;
        this.y = y;
    }

  
    public int tinhTong() {
        return x + y;
    }

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so nguyen x: ");
        int x = sc.nextInt();

        System.out.print("Nhap so nguyen y: ");
        int y = sc.nextInt();

        b3 pt = new b3(x, y);
        System.out.println("Tong 2 so la: " + pt.tinhTong());
    }
}

