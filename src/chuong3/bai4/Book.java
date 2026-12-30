package chuong3.bai4;

import java.util.Scanner;

public class Book extends TaiLieu {
    private String tenSach;
    private int tongSoSach;
    private int soSachDangMuon;

    public Book() {
        super();
    }

    public Book(String tenSach, int tongSoSach, int soSachDangMuon) {
        super();
        this.tenSach = tenSach;
        this.tongSoSach = tongSoSach;
        this.soSachDangMuon = soSachDangMuon;
    }

    public Book(String maTaiLieu, String tenSach, int tongSoSach, int soSachDangMuon) {
        super(maTaiLieu);
        this.tenSach = tenSach;
        this.tongSoSach = tongSoSach;
        this.soSachDangMuon = soSachDangMuon;
    }

    @Override
    public void nhapThongTin(Scanner scanner) {
        super.nhapThongTin(scanner);
        System.out.print("nhập tên sách: ");
        this.tenSach = scanner.nextLine();

        System.out.print("nhập tổng số sách: ");
        this.tongSoSach = Integer.parseInt(scanner.nextLine());

        System.out.print("nhập số sách đang mượn: ");
        this.soSachDangMuon = Integer.parseInt(scanner.nextLine());
    }

    public void inTenSach() {
        super.hienThiThongTin();
        System.out.println("tên sách: " + this.tenSach);
    }

    public int tinhSoSachConLai() {
        return this.tongSoSach - this.soSachDangMuon;
    }
}
