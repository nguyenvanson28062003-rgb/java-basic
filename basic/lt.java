import java.util.Scanner;
import java.util.ArrayList;


public class lt {
    public static int demUoc(int a) {
        int count = 0;
        for (int i = 1 ; i <= Math.sqrt(a) ; i++) {
            if (a % i == 0) {
                if (i * i == a) count += 1;
                else count += 2;
            }
        }
        return count;
    }

    public static int tongUoc(int a) {
        int sum = 0;
        for (int i = 1 ; i <= Math.sqrt(a) ; i++) {
            if(a % i == 0) {
               if (i * i == a) sum += i;
               else sum += i + a/i;
            }
        }
        return sum;
    }

    public static boolean soNguyenTo(int a) {
        if (a < 2) return false;
        for (int i = 0 ; i <= Math.sqrt(a) ; i++) {
            if(a % i == 0) return false;
        }
        return true;
    }

    public static boolean chuSont(int a) {
        int s = 0;
        if(a < 2) return false;
        while (a != 0) {
            s = a % 10;
            if (s != 2 && s != 3 && s != 5 && s != 7) return false;
            a /= 10;
        }
        return true;
    }
   
    public static boolean chinhPhuong(int a) {
        int s = (int)Math.sqrt(a);
        return s * s == a;
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public static int lcm(int a, int b) {
        return a*b / gcd(a, b);
    }

    public static void phanTich(int a) {
        for (int i = 2 ; i <= (int)Math.sqrt(a) ; i++) {
            if (a % i == 0) {
                while (a % i == 0) {
                    System.out.print(i + " ");
                    a /= i;
                }
            }
            if (a > 1) System.out.print(a);
        }
    }

    public static int bac(int a, int b) {
        int kq = 0;
        for (int i = b; i <= a; i *= b) {
            kq += a / i;
        }
        return kq;
    }

    public static boolean fibo(long n) {
        long [] F = new long[100];
        F[0] = 0;
        F[1] = 1;
        for (int i = 2 ; i <= 92 ; i++) {
            F[i] = F[i - 1] + F[i -2];
        }
        for (int i = 0 ; i <= 92 ; i++) {
            if (F[i] == n) return true;
        }
        return false;
    }
    public static void main(String[] args) {
    Scanner ss = new Scanner(System.in);
    //     int a = ss.nextInt();
    //     int b = ss.nextInt();
    //     int start = (int)Math.ceil(Math.sqrt(a));  // lam tron len
    //     int end = (int)Math.floor(Math.sqrt(b));   // lam tron xuong
    //     for (int i = start ; i <= end ; i++) System.out.println((i*i) + " ");
    // }
        // System.out.println("nhap a: ");
        // int a = ss.nextInt();
        // System.out.println("nhap b: ");
        // int b = ss.nextInt();
        // System.out.println("uoc chung lon nhat cua a va b la: " + gcd(a, b));

      
        // for (int i = 0 ; i < n ; i++) {
        //     boolean check = true;
        //     for (int j = 0 ; j < i ; j++) {
        //         if (create[j] == create[i]) {
        //             check = false;
        //             break;
        //         }
        //     }
        // if (check) System.out.println(create[i] + " ");
        // }



        // int count = 0;
        // for (int i = 0 ; i < n ; i++) {
        //     for (int j = i + 1; j < n ; j++) {
        //         if (create[i] + create[j] == 8) 
        //             count ++;
        //     }
        // }
        // System.out.println(count);



        // mảng đánh dấu
        // int n = ss.nextInt();
        // int[] arr = new int[1000000];
        // for (int i = 0 ; i < n ; i++) arr[i] = ss.nextInt();

        // int[] a = new int[n];
        // for (int k : arr) a[k] = 1;
        // int count = 0;
        // for (int i = 0 ; i < n ; i++) {
        //     if (a[i] == 1) count++;
        // }


        // ArrayList<Integer> list = new ArrayList<>();
        // int n = ss.nextInt();
        // for (int i = 0 ; i < n ; i++) {
        //     int s = ss.nextInt();
        //     list.add(s); // them phan tu vao arrlist
        // }
        // for (int i = 0 ; i < list.size() ; i++) System.out.println(list.get(i));
        // int tmp = ss.nextInt();
        // if (list.contains(tmp)) // kiem tra phan tu co trong arrlist ko
        //      System.out.println(tmp);

        //      int del = ss.nextInt();
        //      list.remove((Object)del); // xoa phan tu trong arrlist
        //      list.set(0,99); // thay doi gia tri trong arrlist 


        int n = ss.nextInt();
        ArrayList<ArrayList<Integer>> truc_toa_do = new ArrayList<>();
        for (int i = 0 ; i < n ; i++) {
            ArrayList<Integer> tmp = new ArrayList<>();
            tmp.add(ss.nextInt()); // hoanh do
            tmp.add(ss.nextInt()); // tung do
            truc_toa_do.add(tmp);
        }

        for (ArrayList<Integer> z : truc_toa_do) {
            System.out.print(z.get(0) + " " + z.get(1));
            System.out.println();
        }
    }
}
