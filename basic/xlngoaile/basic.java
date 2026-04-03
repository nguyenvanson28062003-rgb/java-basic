package basic.xlngoaile;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class basic {

    public static void main(String[] args) {
        
        // try {
        //     int a = sc.nextInt();
        //     int b = sc.nextInt();

        //     int c = a/b;
        //     System.out.println(c);
        // }catch (ArithmeticException e) {
        //     System.out.println(e.getLocalizedMessage());
        // } 
  


        
        try {
            FileWriter writer = new FileWriter("test.txt", true);
            Scanner sc = new Scanner(System.in);
            int a = Integer.parseInt(sc.nextLine());
            String s = sc.nextLine();
            writer.write(a + "\n" + s);
            writer.close();
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }





        try {
            File file = new File("test.txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String x = sc.nextLine();
                System.out.println(x);
            }
           sc.close();

        } catch (Exception e) {
            System.out.println("FILE NOT FOUNT");
        }




    }
}