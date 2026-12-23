package chuong2; 
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class P2bai5 {
    static ArrayList<String> k1 = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        menu();
    }
    public static void menu() {
        while (true) {
            System.out.println("\n QUẢN LÝ HỌ TÊN ");
            System.out.println("1. nhap danh sach ho va ten");
            System.out.println("2. xuat danh sach vua nhap");
            System.out.println("3. xuat danh sach ngau nhien");
            System.out.println("4. sap xep danh sach giam dan va xuat");
            System.out.println("5. tim xoa ho ten tu ban phim");
            System.out.println("6. ket thuc");
            System.out.print("chon chuc nang (1-6): ");
            int chon = sc.nextInt();
            sc.nextLine(); 
            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    ngaunhien();
                    break;
                case 4:
                    sapxep();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("ket thuc");
                    System.exit(0);
                default:
                    System.out.println("tu 1 den 6!");
            }
        }
    }
    //  danh sach ho tn
    public static void nhap() {
        while (true) {
            System.out.print("nhap ho va ten: ");
            String hoTen = sc.nextLine();
            k1.add(hoTen);
            System.out.print("nhap them(khong nhap nua thi nhap N)? ");
            String tiepTuc = sc.nextLine();
            if (tiepTuc.equalsIgnoreCase("N")) {
                break;
            }
        }
    }
    // xuat
    public static void xuat() {
        System.out.println(" danh sach ho va ten");
        for (String ten : k1) {
            System.out.println(ten);
        }
    }
    public static void ngaunhien() {
        Collections.shuffle(k1); // trộn ngau nhie
        System.out.println("danh sach ngau nhien");
        xuat();
    }
    public static void sapxep() {
        Collections.sort(k1);    // sx tang
        Collections.reverse(k1); // đảo giảm di
        System.out.println("danh sach sx giam dan");
        xuat();
    }
    public static void xoa() {
        System.out.print("nhap ten can xoa: ");
        String tenCanXoa = sc.nextLine();
        boolean tmThay = false;
        for (int i = 0; i < k1.size(); i++) {
            if (k1.get(i).equalsIgnoreCase(tenCanXoa)) {
                k1.remove(i);
                tmThay = true;
                System.out.println("xoa thanh cong : " + tenCanXoa);
                break; 
            }
        }
            if (!tmThay) {
            System.out.println(" k tim thay ho va ten trong danh sach");
        }
    }
}
