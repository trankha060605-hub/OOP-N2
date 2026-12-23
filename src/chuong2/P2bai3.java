package chuong2; 
import java.util.ArrayList;
import java.util.Scanner;
public class P2bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> z1 = new ArrayList<>();
        System.out.print("nhap so svien can them (n): ");
        int n = sc.nextInt();
        sc.nextLine(); 
        for (int i = 0; i < n; i++) {
            System.out.print("nhap ho & ten SV " + (i + 1) + ": ");
            String hoTen = sc.nextLine();
            z1.add(hoTen);
        }
        //  hien thi tat cả dsach svien
        System.out.println("\n danh sach SV");
        for (int i = 0; i < z1.size(); i++) {
            System.out.println((i + 1) + ". " + z1.get(i));
        }
        //  hien thi tong Sv
        System.out.println("tong SV trg danhsach: " +z1.size());
        sc.close();
    }
}
