package chuong2;

public class NhanVien13 {
   
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public NhanVien13() {
    }

    public NhanVien13(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }
    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Lỗi: Lương cơ bản phải lớn hơn 0!");
        }
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("Lỗi: Số ngày công chỉ nhận giá trị từ 0 đến 31!");
        }
    }
    public double tinhLuongThucLinh() {
        return this.luongCoBan * this.soNgayCong / 26.0;
    }
    public void hienthi() {
        System.out.println("ma NV: " + maNhanVien + " | ho ten: " + hoTen
                + " | luong co ban: " + luongCoBan + " | so ngay cong: " + soNgayCong
                + " | luong thuc linh: " + tinhLuongThucLinh());
    }

    public static void main(String[] args) {
        NhanVien13 nv1 = new NhanVien13("NV01", "sieunhangao", 25, 26);
        nv1.hienthi();

        System.out.println("thu kiem tra dieu kien");
        nv1.setLuongCoBan(-500); // lỗi
        nv1.setSoNgayCong(35);       // lỗi

        System.out.println("cap nhap ngay thanh cong");
        nv1.setSoNgayCong(20);
        nv1.hienthi();
    }
}

