import java.util.Collection;
import java.util.Scanner;

public class person {
    protected String ten;
    protected String ngaySinh;
    protected String diaChi;


    public void nhap(Scanner sc) {
        System.out.print("nhap ten: ");
        ten = sc.nextLine();
        System.out.print("nhap ngay sinh: ");
        ngaySinh = sc.nextLine();
        System.out.print("nhap dia chi: ");
        diaChi = sc.nextLine();
    }


    public String chuanHoaTen(String t) {
        String[] arr = t.toLowerCase().trim().split("\\s+");
        String z = "";
        for (String x : arr) {
            z += Character.toUpperCase(x.charAt(0));
            for (int i = 1; i < x.length(); i++) {
                z += x.charAt(i);
            } 
            z += " ";
        }
        return z.trim();
    }


    public String chuanHoaNS(String a) {
        String[] arr = a.trim().split("/");
        return a = String.format("%02d/%02d/%04d", Integer.parseInt(arr[0]), Integer.parseInt(arr[1]), Integer.parseInt(arr[2]));
    }


    public String getTen() {return ten;}


    @Override
    public String toString() {
        return chuanHoaTen(ten) + " " + chuanHoaNS(ngaySinh) + " " + diaChi; 
    }


}
