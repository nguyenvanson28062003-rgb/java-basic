import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for (int i = 0 ; i < n ; i++) A[i] = sc.nextInt();
                // Arrays.sort(A);   SORT MANG
        ArrayList<Integer> alist = new ArrayList<>();
        for (int z : A) alist.add(z);
        Collections.sort(alist);
    }
}
