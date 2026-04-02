import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class sv {
    private String Hoten;
    private String msv;
    private String lop;
    private float diemTrungBinh;

    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten sv: ");
        Hoten = sc.nextLine();
        Hoten = chuanHoaTen(Hoten);
        System.out.print("Nhap lop: ");
        lop = sc.nextLine();
        Random ran = new Random();
        int res = ran.nextInt(900000) + 100000;
        msv = "524CNT" + res;
        System.out.print("Nhap diem trung binh: ");
        diemTrungBinh = Float.parseFloat(sc.nextLine());
        System.out.println();
    }


    public String chuanHoaTen(String Hoten) {
        String res = "";
        String[] arr = Hoten.toLowerCase().trim().split("\\s+");
        for (String name : arr) {
            res += Character.toUpperCase(name.charAt(0));
            for (int i = 1; i < name.length(); i++)
                res += name.charAt(i);
            res += " ";
        }
        return res.trim();
    }


    @Override
    public String toString() {
        return Hoten + " | " + msv + " | " + lop + " | " + diemTrungBinh + " | " + "\n";
    }


    public String getHoTen() {return Hoten;}
    public float getDiem() {return diemTrungBinh;}


    public sv displayTheoDiem(float diem) {
        if (Math.abs(diem - getDiem()) < 0.001f) {
            return this;
        }
        return null;
    }


    public sv searchHoTen(String name) {
        if (name.equalsIgnoreCase(getHoTen())) return this;
        return null;
    }



    public static void main(String[] args) {
        ArrayList<sv> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\n");
        System.out.println("\t\t\t\tMENU HE THONG");
        System.out.println("\t\t1. Nhap danh sach sinh vien");
        System.out.println("\t\t2. Xuat danh sach sinh vien");
        System.out.println("\t\t3. Xuat danh sach sinh vien theo khoang diem");
        System.out.println("\t\t4. Tim sinh vien theo ho ten");
        System.out.println("\t\t5. Tim va sua sinh vien theo ho ten");
        System.out.println("\t\t6. Tim va xoa sinh vien theo ho ten");
        System.out.println("\t\t7. Exit");
        System.out.println();

        System.out.print("nhap lua chon: ");
        int chon = Integer.parseInt(sc.nextLine());
        System.out.println();
        switch (chon) {
            case 1: {
                System.out.print("Nhap so sinh vien muon them: ");
                int n = Integer.parseInt(sc.nextLine());
                for (int i = 0; i < n; i++) {
                    sv sinhvien = new sv();
                    sinhvien.nhap(sc);
                    list.add(sinhvien);
                }
                break;
            }
                
            
            case 2: {
                for (sv sv : list) {
                    System.out.println(sv);
                }
                break;
            }


            case 3: {
                System.out.print("Nhap khoang diem: ");
                float diem = Float.parseFloat(sc.nextLine());
                for (sv sv : list) {
                    if (sv.displayTheoDiem(diem) != null) {System.out.println(sv);}
                }
                break;
            }


            case 4: {
                System.out.print("Nhap ho ten sv can tim: ");
                String name = sc.nextLine();
                for (sv sv : list) {
                    if (sv.searchHoTen(name) != null) 
                        System.out.println("Thong tin sinh vien can tim: " + "\n" + sv);
                }
                break;
            }


            case 5: {
                System.out.print("Nhap ho ten sinh vien muon sua thong tin: ");
                String name = sc.nextLine();
                for (sv sv : list) {
                    if (sv.searchHoTen(name) != null) {
                        sv.nhap(sc);
                    }
                }
                System.out.println("Sua thong tin thanh cong !!");
                break;
            }


            case 6: {
                System.out.print("Nhap ho ten sinh vien muon xoa: ");
                String name = sc.nextLine();
                int pos = -1;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).getHoTen().equalsIgnoreCase(name)) pos = i;
                }
                if (pos != -1) {
                    list.remove(pos);
                    System.out.println("Xoa thanh cong !!");
                } else System.out.println("Sinh vien khong ton tai !!");
                break;
            }


            case 7: {
                System.out.println("Thoat thanh cong !!");
                System.exit(0);
            }


            default: {
                System.out.println("Lua chon khong hop le !!");
                break;
            }
        }
        } while (true);
    }

}
