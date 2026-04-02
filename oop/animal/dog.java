import java.util.Scanner;

public class Dog extends animal {
    public void nhap(Scanner sc) {
        System.out.print("nhap ten dong vat: ");
        super.setName(sc.nextLine()); 
        super.setAge(sc.nextInt());
        sc.nextLine();
    }

    @Override
    public void makeSound() {System.out.print("gau gau");}

    @Override 
    public String toString {
        return getName() + " " + getAge();
    }
}
