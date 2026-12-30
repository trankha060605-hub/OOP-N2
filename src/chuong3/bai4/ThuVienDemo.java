package chuong3.bai4;

import java.util.Scanner;

public class ThuVienDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Book book = new Book();

        System.out.println(" nhập thông tin sách ");
        book.nhapThongTin(scanner);

        System.out.println("\nthông tin sách ");
        book.inTenSach();
        System.out.println("số sách còn lại trong thư viện: " + book.tinhSoSachConLai());

        scanner.close();
    }
}
