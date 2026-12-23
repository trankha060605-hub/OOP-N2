package chuong2; 
import java.util.ArrayList;
import java.util.Scanner;
public class P2bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> d1 = new ArrayList<>();
        //  nhhap n tu ban phim
        System.out.print("nhap so luong phan tu n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("nhap phan tu thu " + (i + 1) + ": ");
            int so = sc.nextInt();
            d1.add(so);
        }
         //  hien thi n vua nhap
        System.out.println("danh sach so nguyen vua nhap: " + d1);
         //  hien so luong
        System.out.println("so luong phan tu trong danh sach: " + d1.size());
        sc.close();
    }
}