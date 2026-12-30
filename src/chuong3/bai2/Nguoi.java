package chuong3.bai2;

public class Nguoi {
    protected String ten;
    protected int tuoi;

    public Nguoi() {
    }

    public Nguoi(String ten, int tuoi) {
        this.ten = ten;
        this.tuoi = tuoi;
    }

    public void hienThiThongTin() {
        System.out.println("ten: " + ten);
        System.out.println("tuoi: " + tuoi);
    }
}
