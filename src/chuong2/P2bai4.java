package chuong2; 
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class P2bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> k1 = new ArrayList<>();
        // nhap n
        System.out.print("nhap so luong n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("nhap phan tu thu " + (i + 1) + ": ");
            k1.add(sc.nextInt());
        }
         //  sx +
        Collections.sort(k1);
        System.out.println("danh sach sx tang dan: " + k1);
        //  sx -
        Collections.sort(k1, Collections.reverseOrder());
        System.out.println("danh sach sx giam dan: " + k1);
        sc.close();
    }
}
