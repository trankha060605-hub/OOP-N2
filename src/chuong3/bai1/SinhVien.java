package chuong3.bai1;

public class SinhVien extends Nguoi {
    int maSV;

    public SinhVien() {
    }

    public SinhVien(String name, int age, int maSV) {
        super(name, age);
        this.maSV = maSV;
    }

    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien();
        sv1.name = "Sieu Nhan Gao";
        sv1.age = 18;
        sv1.maSV = 123;
        System.out.println(sv1.name);
    }
}
