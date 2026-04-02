package interfaceTest;
import java.util.Scanner;


public class hinhChuNhat implements Ve {
    private float dai;
    private float rong;
    private float chuVi;
    private float dienTich;


    public void nhap(Scanner sc) {
        System.out.print("nhap chieu dai: ");
        dai = Float.parseFloat(sc.nextLine());
        System.out.print("nhap chieu rong: ");
        rong = Float.parseFloat(sc.nextLine());
    }

    @Override
    public void draw() {
        System.out.println("day la hinh chu nhat co chieu dai: " + dai);
        System.out.print(" chieu rong: " + rong);
    }


    @Override 
    public String toString() {
        chuVi = (dai + rong) * 2;
        dienTich = dai * rong;
        return
        "chu vi hinh chu nhat la: " + chuVi + " dien tich hinh chu nhat la: " + dienTich;
    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        hinh ht = new hinh();
        hinhChuNhat hcn = new hinhChuNhat();
        ht.nhap(sc);
        hcn.nhap(sc);

        System.out.println(ht);
        System.out.println(hcn);
    }

}