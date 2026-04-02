import java.util.Scanner;

public class dequy {

    // public static void A(int a) {
    //     if (a > 0) {
    //         System.out.println(a);
    //         A(a/10);
    //         System.out.println("done");
    //     }
    // }

    public static long lt(long a, long b) {
        if (b == 1) return a; 
        if (b == 0) return 1;
        long res = lt(a, b/2);
        if (b % 2 == 0) return res * res;
        else  return res * res * a;
    }


    public static int tong(int a) {
        if (a == 1 || a == 0) return 1;
        if (a <= 0) return 0;
        return a + tong(a - 1);
    }


    public static long gt(long a) {
        if (a == 1) return 1;
        return a * gt(a - 1);
    }


    public static int dem(int a) {
        if (a < 10) return 1;
        return  1 + dem(a / 10);
    }
    
    
    public static int F(int a) {
        if (a == 0) return 0;
        if (a == 1 || a == 2) return 1;
        int fibo = F(a - 1) + F(a - 2);
        return fibo;
    } 


    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return a = gcd (b, a % b);
    }


    public static void nhiphan(int a) {
        if (a < 2) System.out.println(a);
        else {
            nhiphan(a / 2);
            System.out.println(a % 2);
        }
    }


    public static int demSo(int a) {
        if (a < 10)  return 1;
        else return 1 + demSo(a % 10);
    }

    
    public static int demThaoTac(int n) {
        if (n == 1) return 0;
        int res = demThaoTac(n - 1);
        if (n % 2 == 0) {
            res = Math.min(res, demThaoTac(n / 2));
        }
        if (n % 3 == 0) {
            res = Math.min(res, demThaoTac(n / 3));
        }
        return 1 + res;
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
    }
}
