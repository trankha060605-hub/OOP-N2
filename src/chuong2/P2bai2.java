package chuong2; 
import java.util.ArrayList;
import java.util.Scanner;
public class P2bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> d1 = new ArrayList<>();
        // nhap so thuc n
        System.out.print("nhap so luong phan tu n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("nhap so thuc " + (i + 1) + ": ");
            double s = sc.nextDouble();
            d1.add(s);
        }
        //  xuat
        System.out.println("danh sach so thuc: " + d1);
         //  tinh tong 
        double tong = 0;
        for (double x : d1) {
            tong += x;
        }
        System.out.println("tong cac phan tu: " + tong);
        //  tinh tb+ cua ds
        if (d1.size() > 0) {
            double trungBinh = tong / d1.size();
            System.out.println("trung binh cong: " + trungBinh);
        } else {
            System.out.println("khong the tinh trung binh");
        }
        sc.close();
    }
}
