package interfaceTest;

import java.util.Scanner;

import javax.print.FlavorException;



public class hinh implements Ve {

    private float banKinh;
    private float chuVi;
    private float dienTich;

    

    public void nhap(Scanner sc) {
        System.out.print("nhap ban kinh: ");
        banKinh = Float.parseFloat(sc.nextLine());
    }

    @Override
    public void draw() {
        System.out.println("day la hinh tron co ban kinh " + banKinh);
    }

    @Override
    public String toString() {
        dienTich = (float)(banKinh * banKinh * Math.PI);
        chuVi = (float)(banKinh * 2 * Math.PI);
        return "dien tich hinh tron: " + dienTich + " chu vi hinh tron: " + chuVi;
    }


}


