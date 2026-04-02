import java.util.Scanner;

public abstract class Shape {
    private String color;


    public abstract void nhap(Scanner sc);
    public abstract void describe();

    public abstract String toString();


    public String getColor() {return color;}
    public void setColor(String color) {this.color = color;}


}
