import java.util.Scanner;

public class taikhoan {
    private String stk;
    private String chuTK;
    private double soDu;

    public double napTien(String a, Scanner sc) {
        if (!a.equals(stk)) return -1;
        System.out.print("nhap so tien muon nap: ");
        String x = sc.nextLine();
        System.out.println("nap tien thanh cong !");
        return soDu = Double.parseDouble(x) + getSoDu();
    }


    public double getSoDu() {return soDu;}


    public boolean rutTien(String a, Scanner sc) {
        if (!a.equals(stk)) return false;
        System.out.print("nhap so tien muon rut: ");
        String x = sc.nextLine();
        if (Double.parseDouble(x) > getSoDu()) return false;
        soDu -= Double.parseDouble(x);
        System.out.print("rut tien thanh cong !!");
        return true;
    } 

}
