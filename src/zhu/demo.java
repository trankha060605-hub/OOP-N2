package zhu;

public class demo {
private String hoTen;
private double diem;

public demo(String hoTen, double diem) {
    this.hoTen = hoTen;
    this.diem = diem;
}
public String getHoTen() {
    return hoTen;
}
public void setHoTen(String hoTen) {
    this.hoTen = hoTen;
}
public double getDiem() {
    return diem;
}
public void setDiem(double diem) {
    this.diem = diem;
}

public static void main(String[] args) {
    demo d1 = new demo(null, 0);
    d1.setDiem(0);
    System.out.println(d1.getDiem());
}


    
    }

    

