import java.util.Scanner;

public abstract class animal {
    private String name;
    private int age;

    public abstract void makeSound();
    public abstract void nhap();
    
    public void setName(String name) {this.name = name;}
    public void setAge(int age) {this.age = age;}
    public String getName() {return name;}
    public int getAge() {return age;}


    public abstract String toString();
    
}





