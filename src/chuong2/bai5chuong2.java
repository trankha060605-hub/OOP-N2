package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai5chuong2 {
    Scanner sc = new Scanner(System.in);
    ArrayList<String> ds = new ArrayList<>();

    public void nhap() {
        System.out.println("...............................");
        System.out.println("NHAP DANH SACH HO TEN");
        System.out.print("Nhap so luong danh sach: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Ho ten nguoi thu " + (i + 1) + ": ");
            ds.add(sc.nextLine());
        }
    }

    public void xuat() {
        System.out.println("...............................");
        System.out.println("DANH SACH HO TEN:");
        for (String ten : ds) {
            System.out.println("- " + ten);
        }
    }

    public void sapxep() {
        System.out.println("...............................");
        System.out.println("SAP XEP DANH SACH GIAM DAN:");
        Collections.sort(ds);
        Collections.reverse(ds);
        xuat();
    }

    public void ngaunhien() {
        System.out.println("...............................");
        System.out.println("DANH SACH NGAU NHIEN:");
        Collections.shuffle(ds);
        xuat();
    }

    public void xoa() {
        System.out.println("...............................");
        System.out.print("Nhap ten can xoa: ");
        String ten = sc.nextLine();
        boolean timThay = false;

        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).equalsIgnoreCase(ten)) {
                ds.remove(i);
                timThay = true;
                break;
            }
        }

        if (timThay) {
            System.out.println("DA TIM THAY VA XOA THANH CONG!");
            xuat();
        } else {
            System.out.println("KHONG TIM THAY TEN TRONG DANH SACH!");
        }
    }

    public void menu() {
        int chon;
        do {
            System.out.println("\n Menu");
            System.out.println("1. Nhap danh sach ho ten");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Sap xep giam dan va xuat");
            System.out.println("4. Xuat danh sach ngau nhien");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Moi ban chon (0 - 5): ");
            
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    sapxep();
                    break;
                case 4:
                    ngaunhien();
                    break;
                case 5:
                    xoa();
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Chon sai! Vui long chi chon tu 0 den 5.");
            }
        } while (chon != 0);
    }

    public static void main(String[] args) {
        bai5chuong2 b5 = new bai5chuong2();
        b5.menu();
    }
}
