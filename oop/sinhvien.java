import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class sinhvien {

    public String msv;
    public String ten;

    public float gpa;
    public String ngay_sinh;

    public sinhvien() {};

    public sinhvien(String hoTen, float gpa) {
        this.ten = hoTen;
        this.gpa = gpa;
    }


    public void nhap(Scanner sc) {
        System.out.print("nhap ten sinh vien: ");
        ten = sc.nextLine();
        System.out.print("nhap msv: ");
        msv = sc.nextLine();
        System.out.print("nhap ngay sinh: ");
        ngay_sinh = sc.nextLine();
        System.out.print("nhap gpa: ");
        gpa = Float.parseFloat(sc.nextLine());
        System.out.println();
    }


    public void xuat() {
        System.out.println("ho ten sv: " + chuanhoaTen(ten));
        System.out.println("ma sv: " + msv);
        System.out.println("gpa: " + gpa);
        System.out.println(xepLoai());
    }


    public String chuanhoaTen(String ten) {
        String res = "";
        String[] arr = ten.toLowerCase().trim().split("\\s+");
        for (String x : arr) {
            res += Character.toUpperCase(x.charAt(0));
            for (int i = 1; i < x.length(); i++) {
                res += x.charAt(i);
            }
             res += " ";
        }
        return res.trim();
    }


    public String chuanHoaNgaySinh(String ngaysinh) {
        String[] arr = ngaysinh.trim().split("/");
            String d = arr[0];
            String m = arr[1];
            String y = arr[2];
        if (d.length() == 1) d = "0" + d;
        if (m.length() == 1) m = "0" + m;
        return d + "/" + m + "/" + y; 
    }


    public String chuanHoaNgaySinh_2(String ngaysinh) {
        String[] arr = ngaysinh.split("/");
        return ngaysinh = String.format("%02d/%02d/%04d", Integer.parseInt(arr[0]), Integer.parseInt(arr[1]), Integer.parseInt(arr[2]));
    }


    public String xepLoai() {
        if (this.gpa <= 5 && this.gpa >= 0) return "kem";
        else if (this.gpa <= 8  && this.gpa > 5) return "kha";
        return "gioi";
    }


    public boolean check(String a) {
        String[] arr = a.trim().split("/");

        int d = Integer.parseInt(arr[0]);
        int m = Integer.parseInt(arr[1]);
        int y = Integer.parseInt(arr[2]);

        int date = y * 10000 + m * 100 + d;

        return date >= 20020730;
}




    public double getGpa() {return gpa;}
    public String getMa() {return msv;}
    


    @Override
    public String toString() {
        return chuanhoaTen(ten) + " " + 
                chuanHoaNgaySinh_2(ngay_sinh) + " " + 
                msv + " " + gpa + " " + xepLoai();
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<sinhvien> av = new ArrayList<>();
        System.out.print("nhap so luong sv: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            sinhvien sv = new sinhvien();
            sv.nhap(sc);
            av.add(sv);
        }
        Collections.sort(av, new Comparator<sinhvien>(){
            public int compare(sinhvien x, sinhvien y) {
                if (x.getGpa() != y.getGpa()) return Double.compare(y.getGpa(), x.getGpa());
                else return x.getMa().compareTo(y.getMa());
            }
        });

        for (sinhvien sv : av) {
            if (sv.getGpa() >= 2.5) System.out.println(sv);
        }
        
    }
}