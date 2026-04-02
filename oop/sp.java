import java.util.Scanner;

public class sp {
    public String tenSanpham;
    public double donGia;
    public double giamGia;
    
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap ten san pham: ");
        tenSanpham = sc.nextLine();
        System.out.print("nhap gia san pham: ");
        donGia = sc.nextDouble();
        System.out.print("nhap % giam gia: ");
        giamGia = sc.nextDouble();
    }

    public double thueNhapkhau() {
        return this.donGia / 100 * 10;
    }

    public void xuat() {
        System.out.println("ten sp: " + tenSanpham);
        System.out.printf("gia sp: %.1f\n", donGia);
        System.out.printf("giam gia: %.1f %%\n", giamGia);
        System.out.printf("thue nhap khau: %.1f\n", thueNhapkhau());
        System.out.println("thanh tien: " + (donGia - (donGia / 100 * giamGia) + thueNhapkhau()));
    }


    public static void main(String[] args) {
        sp sp1 = new sp();
        sp1.nhap();
        sp1.xuat();
    }
}
