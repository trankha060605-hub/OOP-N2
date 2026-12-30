package chuong3.bai4;

import java.util.Scanner;

public class TaiLieu {
    protected String maTaiLieu;

    public TaiLieu() {
    }

    public TaiLieu(String maTaiLieu) {
        this.maTaiLieu = maTaiLieu;
    }

    public void nhapThongTin(Scanner scanner) {
        System.out.print("nhập mã tài liệu: ");
        this.maTaiLieu = scanner.nextLine();
    }

    public void hienThiThongTin() {
        System.out.println("mã tài liệu: " + this.maTaiLieu);
    }
}
