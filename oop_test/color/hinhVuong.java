import java.util.Scanner;

public class hinhVuong extends Shape {
    private float canh;
    private float chuVi;
    private float dienTich;

    @Override
    public void nhap(Scanner sc) {
        canh = sc.nextFloat();
        sc.nextLine();
        setColor(sc.nextLine());
    }


    @Override
    public void describe() {System.out.println(getColor() + " co 4 canh bang nhau va 4 goc vuong");}


    @Override 
    public String toString() {
        dienTich = canh * canh;
        chuVi = canh *4;
        return canh + " " + chuVi + " "  + dienTich;
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HinhChuNhat hcn = new HinhChuNhat();
        hcn.nhap(sc);

        hinhVuong hv = new hinhVuong();
        hv.nhap(sc);

        System.out.println(hcn + " " + hv);
    }

}
