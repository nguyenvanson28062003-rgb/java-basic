import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class string {

    public static String inHoa(String a) {
        String z = "";
       for (int i = 0; i < a.length(); i++) {
        char c = a.charAt(i);
        if (Character.isLowerCase(c)) c = Character.toUpperCase(c);
        z += c;
       }
       return z;
    }

    public static String inThuong(String a) {
        String z = "";
        for (char x : a.toCharArray()) {
            if (Character.isUpperCase(x)) {
                x = Character.toLowerCase(x);
            }
            z += x;
        }
        return z;
    }

    public static void nguoc(String a) {
        for (int i = a.length() - 1; i >= 0; i--) System.out.print(a.charAt(i));
    }

    public static int tongChuSo(String a) {
        int sum = 0;
        for (char z : a.toCharArray()) {
            if (Character.isDigit(z)) 
                sum += (z - '0');
        }
        return sum;
    }

    public static boolean soDep(String a) {
        for (int i = 1; i < a.length(); i++) {
            if (Math.abs(a.charAt(i) - a.charAt(i - 1)) != 1) return false;
        }
        return true;
    }

    public static String chen(String a) {
        int count = 0;
        String s = "";
        for (int i = a.length() - 1; i >= 0; i--) {
            count++;
            s = a.charAt(i) + s;
            if (count % 3 == 0 && i != 0) s = "," + s; 
        }
        return s;
    }

    public static int demInHoa(String a) {
        int count = 0;
        for (char z : a.toCharArray()) {
            if (Character.isUpperCase(z)) count++;
        }
        return count;
    }

    public static int demKhacNhau(String a) {
        HashSet<String> hset = new HashSet<>();
        a = a.toUpperCase();
        String[] arr = a.split("\\s+");
        for (String z : arr) hset.add(z);
        return hset.size();
    }

    public static void kiTuXuatHien(String a) {
        TreeMap<Character, Integer> tmap = new TreeMap<>();
        for (char x : a.toCharArray()) {
            tmap.put(x,tmap.getOrDefault(x,0) + 1);
        }
        for (char key : tmap.keySet()) System.out.println(key + " " + tmap.get(key));
    }

    public static void tuXuatHien(String a) {
        TreeMap<String, Integer> tmap = new TreeMap<>();
        String[] arr = a.trim().split("\\s+");
        for (String x : arr) {
            if (tmap.containsKey(x)) {
                tmap.put(x, tmap.get(x) + 1);
            } else tmap.put(x, 1);
        }
        for (String key : tmap.keySet()) System.out.println(key + " " + tmap.get(key));
    }

    public static String ngaySinh(String a, String b) {
       String[] Ty = a.trim().split("/");
       String[] Teo = b.trim().split("/");

       int yT = Integer.parseInt(Ty[2]);
       int mT = Integer.parseInt(Ty[1]);
       int dT = Integer.parseInt(Ty[0]);

       int yTeo = Integer.parseInt(Teo[2]);
       int mTeo = Integer.parseInt(Teo[1]);
       int dTeo = Integer.parseInt(Teo[0]);

        if (yT > yTeo) return "28 teach";
        else if (yT == yTeo) {
            if (mT > mTeo) return "28 teach";
            else if (mT == mTeo) {
                if (dT > dTeo) return "28 teach";
                else if (dT == dTeo) return "29 teach";
            else return "30 teach";
            }
            else return "30 teach";
        }
        else return "30 teach"; 
    }

    public static String convertName(String a) {
        String x = "";
        String[] arr = a.trim().toLowerCase().split("\\s+");
        for (String b : arr) {
            x += Character.toUpperCase(b.charAt(0));
            for (int i = 1; i < b.length(); i++) {
                x += b.charAt(i);
            }
            x += " ";
        }
        return x.trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = Integer.parseInt(sc.nextLine());
        // String s = sc.nextLine();
        // System.out.println(n + " " + s);
        // String a = "";
        // while (sc.hasNextLine()) {
        //     a = sc.nextLine();
        // }
        // System.out.println(a + " ");

        // String s = sc.nextLine();
        // String[] arrS = s.trim().split("\\s+"); //tach cac tu, bo qua dau cach, tra ve arr chua cac tu

        // Arrays.sort(arrS);
        // for (String a : arrS) System.out.print(a + " ");


        String s = sc.nextLine();
        StringTokenizer st = new StringTokenizer(s);
        while (st.hasMoreTokens()) {  // tach cac ki tu trong chuoi
            System.out.println(st.nextToken());
        }

        String x = sc.nextLine();
        StringBuilder sb = new StringBuilder(x);
        sb.delete(0, 0);
        System.out.println(sb.toString());
        sb.setCharAt(5, '%');
        System.out.println(sb.toString());
        sb.reverse();
        System.out.println(sb.toString());

    }
}
