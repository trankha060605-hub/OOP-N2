package chuong2;

public class b10SinhVien {
    //  Khai bao private
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    // Ham tao khong tham so , co tham so
    public b10SinhVien() {
    }

    public b10SinhVien(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi); // setter kt dk tuoi ngy ki  tao
        setDiemTrungBinh(diemTrungBinh); // setter  ktra dkien diem
    }

    //  getter / setter
    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("lỗi: tuổi phải từ 18 đến 100!");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("lỗi: điểm trung bình phải từ 0.0 đến 10.0!");
        }
    }

    //  xep loai hoc luc , hien thong tin
    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) {
            return "giỏi";
        } else if (diemTrungBinh >= 6.5) {
            return "khá";
        } else if (diemTrungBinh >= 5.0) {
            return "trung bình";
        } else {
            return "yếu";
        }
    }

    public void hienThiThongTin() {
        System.out.println("mã sinh viên: " + maSinhVien);
        System.out.println("họ tên: " + hoTen);
        System.out.println("tuổi: " + tuoi);
        System.out.println("điểm trung bình: " + diemTrungBinh);
        System.out.println("xếp loại học lực: " + xepLoaiHocLuc());
    }

    //  Ham main kiem tra chuong trinh
    public static void main(String[] args) {
        // Tao sv = constructor day du tham so
        b10SinhVien sv1 = new b10SinhVien("501260124", "Từ Kim Bảo Châu", 18, 8);
        System.out.println(" thông tin sinh viên 1 ");
        sv1.hienThiThongTin();

        System.out.println("\n điều kiện bị lỗi ");
        b10SinhVien sv2 = new b10SinhVien();
        sv2.setMaSinhVien("50......");
        sv2.setHoTen("siêu nhân gao");
        sv2.setTuoi(15); // Tuoi < 18 -> se bao loi
        sv2.setTuoi(19); // Hop le
        sv2.setDiemTrungBinh(11.0); // Diem > 10 -> se bao loi
        sv2.setDiemTrungBinh(7.2); // Hop le
        sv2.hienThiThongTin();
    }
}

