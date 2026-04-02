import java.util.Scanner;

public class HinhChuNhat extends Shape {
    private float chieuDai;
    private float chieuRong;
    private float chuVi;
    private float dienTich;


    @Override
    public void nhap(Scanner sc) {
        chieuDai = sc.nextFloat();
        chieuRong = sc.nextFloat();
        sc.nextLine();
        setColor(sc.nextLine());
    }

    @Override
    public void describe() {System.out.println(getColor() + " co 4 canh va 4 goc vuong");}

    @Override
    public String toString() {
        chuVi = (chieuDai + chieuRong) * 2;
        dienTich = chieuDai * chieuRong;
        return chieuDai + " " + chieuRong + " " + chuVi + " " + dienTich;
    }
}



