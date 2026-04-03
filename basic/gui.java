package basic;

import java.util.Scanner;

import javax.swing.JFrame;

public class gui {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        JFrame frame = new JFrame("New Frame");
        frame.setSize(300,300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
