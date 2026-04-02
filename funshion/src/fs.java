import java.util.Scanner;

public class fs {
    void display() {
    System.out.println("xin chao 28 tech");
    System.out.println("ham void");
    System.out.println("28tech.com.vn");
}


public static void xinChao(int a) {
    System.out.println("Nguyen Van Son");
    System.out.println("xin chao");
}


public static void test(int a, int b, int c) {
    int sum = a + b + c;
    System.out.println(a + " " + b + " " + c);
    System.out.println(sum);
    System.out.println("ket thuc");
}


public static int test_1(int a, int b, int c) {
    System.out.println("28tech.com.vn");
    System.out.println(2*a + " " + 3*b + " " + 4*c);
    return 2*a + 3*b + 4*c;

}


public static int test_3(int n) {
    int sum = 0;
    if (n == 0) return 1;
    while (n != 0) {
        int s = n % 10;
        sum += s;
        n /= 10;
    }
     return sum;
}


public static boolean test_4(int a) {
    int sum = 0;
    if (a == 0) sum = 1;
    while (a != 0) {
        sum += a % 10;
        a /= 10;
    }
    if (sum % 10 == 8) return true;
    return false;
}


public static boolean test_5(int a) {
    int chan = 0;
    int le = 0;
    if (a >= 0 && a <= 9) return false;
    while (a != 0) {
        int s = a % 10;
        if (s % 2 == 0) chan ++;
        else le ++;
        a /= 10;
    } 
    return chan == le;
}


public static boolean test_6(int a) {
    boolean check_6 = false;
    int c = 0;
    int l = 0;
    int sum = 0;
  if (a >= 0 && a <= 9) return false;
  while (a != 0) {
    int s = a % 10;
    if (s == 6) check_6 = true;
    if (s % 2 == 0) c++;
    else l++;
    sum += s;
    a /= 10;
  }
  return check_6 && l > c && sum % 2 == 0;
}


public static boolean tang(int a) {
    if (a >= 0 && a <= 9) return false;
    int check = a % 10;
    a /= 10;
    while (a != 0) {
        if (a % 10 >= check) return false;
        check = a % 10;
        a /= 10;
    }
    return true;
}


public static boolean thuan_nghich(int a) {
    int check = 0;
    int tmp = a;
    if (a >= 0 && a <= 9) return false;
    while (a != 0) {
        int s = a % 10;
        check = check*10 + s;
        a /= 10;
    }
    return check == tmp;
}


public static int demUoc(int a) {
    int count = 0;
    for (int i = 1 ; i <= Math.sqrt(a) ; i++) {
        if (a % i == 0) {
            if (i*i == a) count++;
            else count += 2;
        }
    }
    return count;
}


public static int tongUoc(int a) {
    int sum = 0;
    for (int i = 1 ; i <= Math.sqrt(a) ; i++) {
        if (a % i == 0) {
            if (i*i == a) sum += i;
            else sum += i + a/i;
        }
    }
    return sum;
}


public static boolean nguyenTo(int a) {
    if (a < 2) return false;
    int count = 0;
    for (int i = 2 ; i*i <= a; i++) {
        if (a % i == 0) return false;
    }
    return true;
}


public static boolean chuSont(int a) {
    if (a <= 0) return false;
    while (a != 0) {
        int n = a % 10;
        if (n != 2 && n != 3 && n != 5 && n != 7) return false;
        a /= 10;
    }
    return true;
}




    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);

        System.out.println("nhap a: ");
        float a = ss.nextFloat();   
        System.out.println("nhap b: ");
        float b = ss.nextFloat();
        if (a == 0) {
            if (b == 0) System.out.println("pt co vo so no");
            else System.out.println("pt vo no");
        }
        else System.out.println("no cua pt la: " + (-b/a));
    }
}
