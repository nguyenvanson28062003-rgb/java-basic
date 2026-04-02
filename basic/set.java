import java.util.HashSet;
import java.util.Scanner;
import java.util.TreeSet;
public class set {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        // HashSet<Integer> hset = new HashSet<>();
        // int n = sc.nextInt();
        // for (int i = 0 ; i < n ; i++) {
        //     hset.add(sc.nextInt());
        // }
        // System.out.println();
        // for (int h : hset) {        HASHSET
        //     System.out.print(h + " ");
        // }
        // System.out.println("\n");
        // int query = sc.nextInt();
        // while (query-- > 0) {
        //     int tmp = sc.nextInt();
        //     System.out.println(hset.contains(tmp));
        // } 
        

        // //          TREESET
        // TreeSet<Character> tset = new TreeSet<>();
        // int n = sc.nextInt();
        // for (int i = 0 ; i < n ; i++) {
        //     Character c = sc.next().charAt(0);
        //     tset.add(c);
        // }
        // System.out.println("\n");
        // for (Character x : tset) System.out.print(x + " ");
        // System.out.println("\n");
        // System.out.println("thu tu tu dien lon nhat: " + tset.last());
        // System.out.println("thu tu tu dien nho nhat: " + tset.first());


        int n = sc.nextInt();
        int[] A = new int[n];
        HashSet<Integer> hset = new HashSet<>();
        for (int i = 0 ; i < n ; i++) A[i] = sc.nextInt();

        int m = sc.nextInt();
        for (int i = 0 ; i < m ; i++) hset.add(sc.nextInt());

        for (int i = 0 ; i < n ; i++) {
            if (hset.contains(A[i])) System.out.print(A[i] + " ");
        }


    }
    
}