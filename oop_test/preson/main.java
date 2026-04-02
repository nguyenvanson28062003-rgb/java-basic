import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<students> st = new ArrayList<>();

        System.out.print("Nhap so luong sv: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            students ps = new students();
            ps.nhap(sc);
            st.add(ps);
        }

        // sort theo tên cuối
        st.sort((a, b) -> {
            String[] x = a.getTen().trim().split("\\s+");
            String[] y = b.getTen().trim().split("\\s+");

            String tenA = x[x.length - 1];
            String tenB = y[y.length - 1];

            if (!tenA.equals(tenB)) {
                return tenA.compareTo(tenB);
            }
            return a.getTen().compareTo(b.getTen());
        });

        for (students ss : st) {
            System.out.println(ss);
        }
}
