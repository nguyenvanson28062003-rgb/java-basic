package basic;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class search {
    // public static boolean binarySearch(int[] A, int l, int r, int x) {
    //     while (l <= r) {
    //         int mid = (l + r)/2;
    //     if (A[mid] == x) return true;
    //     else if (A[mid] > x) r = mid - 1;
    //     else l = mid + 1;
    //     }
    //     return false;
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) 
            arr[i] = sc.nextInt();
        Arrays.sort(arr);
        for (int x : arr) System.out.print(x + " ");
        System.out.println("\n");
        
        int query = sc.nextInt();
        while (query-- > 0) {
            int x = sc.nextInt();
            if (Arrays.binarySearch(arr, x) >= 0) System.out.println("tim thay " + x + "\n");
        }
    }
}
