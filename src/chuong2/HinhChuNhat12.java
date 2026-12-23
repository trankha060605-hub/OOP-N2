package chuong2;

public class HinhChuNhat12 {
    private double chieuDai = 1.0;
    private double chieuRong = 1.0;

    public HinhChuNhat12() {
    }

    public HinhChuNhat12(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("loi chieu dai phai lon > 0");
        }
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("loi chieu rong phai > 0");
        }
    }
    public double tinhChuVi() {
        return (this.chieuDai + this.chieuRong) * 2;
    }

    public double tinhDienTich() {
        return this.chieuDai * this.chieuRong;
    }

    public boolean kiemTraHinhVuong() {
        return this.chieuDai == this.chieuRong;
    }

    public void hienThiThongTin() {
        System.out.println("chieu dai: " + chieuDai + " | chieu rong: " + chieuRong
                + " | chu vi: " + tinhChuVi() + " | dien tich: " + tinhDienTich()
                + " | la hinh vuong " + (kiemTraHinhVuong() ? "Dung" : "Sai"));
    }

    public static void main(String[] args) {
        HinhChuNhat12 hcn1 = new HinhChuNhat12();
        System.out.print("hinh 1 (MĐ): ");
        hcn1.hienThiThongTin();

        HinhChuNhat12 hcn2 = new HinhChuNhat12(5.5, 3.0);
        System.out.print("hinh 2 (5.5 x 3.0): ");
        hcn2.hienThiThongTin();

        System.out.println("thu nhap so am");
        hcn2.setChieuDai(-4);
        hcn2.setChieuRong(0);
    }
}
