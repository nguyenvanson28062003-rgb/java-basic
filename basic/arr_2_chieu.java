import java.util.ArrayList;
import java.util.Scanner;

public class arr_2_chieu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        // int [][] Arr = new int[n][m];
        // for (int i = 0 ; i < n ; i++) {
        //     for (int j = 0 ; j < m ; j++) {
        //         Arr[i][j] = sc.nextInt();
        //     }
        // }


        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < m; j++) System.out.print(Arr[i][j] + " ");
        // }


        ArrayList<ArrayList<Integer>> al = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            al.add(new ArrayList<>());

            for (int j = 0; j < m; j++) {
                al.get(i).add(sc.nextInt());
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(al.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }
}
