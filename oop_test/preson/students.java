import java.util.Scanner;

public class students extends person {
    private String msv;
    private float gpa;
    private String lop;
    
    @Override 
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("nhap msv: ");
        msv = sc.nextLine();
        System.out.print("nhap diem gpa: ");
        gpa = Float.parseFloat(sc.nextLine());
        System.out.print("nhap lop: ");
        lop = sc.nextLine();
    }

    @Override
    public String toString() {
        return super.toString() + 
        msv + " " + gpa + " " + lop + " ";
    }
}
