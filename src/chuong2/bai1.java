 package chuong2;

public class bai1 {
    // khai bao thuoc tinh ho ten va tuoi
    /*String HoTen;
    int tuoi;*/
    int x;
    int y;
    String hoTen;

    // constructor/ ham khoi tao ko co tham so
    public bai1() {
        this.x = 0;
        this.y = 0;
    }

    // khai bao phuong thuc/ham
    void hienthi() {
        System.out.println("Ho ten: Bao Chau" + ", tuoi:18");
    }

    public static void main(String[] args) {
        bai1 m1 = new bai1();
        m1.hienthi();
    }
}
