package chuong2;
import java.chuong2.dau;
public class demo {
    //B1 Khai bao thuoc tinh
    private String hoTen; //private tinh dong goi
    private double Diem;
    //B2: Tao ham tao/Constructor
    public demo(String hoTen, double diem) {//ham tao co tham so
        this.hoTen = hoTen;
        Diem = diem;
    }
    //B3: Getter/setter
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public double getDiem() {
        return Diem;
    }
    public void setDiem(double diem) {
        if(diem < 0 || diem >10){
            System.out.println("Diem chi hop le tu 0 den 10");
        }else{
            Diem = diem;
        }
        
    }
    public static void main(String[] args) {
        //Tao doi tuong d1
        demo d1 = new demo("An", 8);
        //Thiet lap diem cho sinh vien
        d1.setDiem(11.5);
        System.out.println(d1.getDiem());

        
        
    }
    
}
