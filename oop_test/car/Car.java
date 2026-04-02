package car;

import java.util.Scanner;

public class Car {
    private String Engine;  // dong co
    private String Wheel;   // banh xe
    private String Fuel;    // nhien lieu


    public Car(String Engine, String Wheel, String Fuel) {
        this.Engine = Engine;
        this.Wheel = Wheel;
        this.Fuel = Fuel;
    }


    public void start() {
        System.out.print("khoi dong dong co: ");
        System.out.println(Engine);
    }

    public void stop() {
        System.out.print("dong co dung");
        System.out.println(Engine);
    }




    public class Engine {
        private String loai;
        private String congSuat;


        public Engine(String a, String b) {
            this.loai = a;
            this.congSuat = b;
        } 

         
        public void nhap(Scanner sc) {
            System.out.print("nhap loai dong co: ");
            loai = sc.nextLine();
            System.out.print("nhap cong suat: ");
            congSuat = sc.nextLine();
        }

        @Override
        public String toString() {
            return "loai dong co: " + loai + "\n" + "cong suat: " + congSuat;
        }
        
    }



    public class Wheel {
        private float duongKinh;
        private String loai;
        private double trongLuongXe;


        public Wheel(float a, String b, double d) {
            this.duongKinh = a;
            this.loai = b;
            this.trongLuongXe = d;
        }


        public void nhap(Scanner sc) {
            System.out.print("nhap duong kinh banh xe: ");
            duongKinh = Float.parseFloat(sc.nextLine());
            System.out.print("nhap loai banh xe: ");
            loai = sc.nextLine();
            System.out.print("nhap trong luong banh xe: ");
            trongLuongXe = Float.parseFloat(sc.nextLine());
        }


        public float apSuat(double a, float duongKinh) {
            float banKinh = (float)(duongKinh / 2);
            float dienTich = (float)(banKinh * banKinh * 3.14);
            return (float)(a / dienTich);
        }


        public String toString() {
            return "banh xe loai: " + loai + "\n"
            + "duong kinh: " + duongKinh + "\n"
            + "trong luong: " + trongLuongXe + "\n"
            + "ap suat: " + apSuat(trongLuongXe, duongKinh);
        }

    }


    public class Fuel {
        private float dungTich;
        private String loai;
        private double level;
        private double levelTieuHao;
        private double gia;

        public Fuel(float dungTich, String loai, double level, double levelTieuHao, double gia) {
            this.dungTich = dungTich;
            this.loai = loai;
            this.level = level;
            this.levelTieuHao = levelTieuHao;
            this.gia = gia;
        }
        

        public double getlevel() {return level;}
        public float getDungTich() {return dungTich;}
        public double getGia() {return gia;}
        public void setGia(double gia) {this.gia = gia;}

        
        public void nhap(Scanner sc) {
            System.out.print("nhap dung tich toi da cua dong co: ");
            dungTich = Float.parseFloat(sc.nextLine());
            System.out.print("nhap loai nhien lieu dang su dung: ");
            loai = sc.nextLine();
            System.out.print("nhap muc nhien lieu hien tai: ");
            level = Double.parseDouble(sc.nextLine());
            System.out.print("nhap muc nhien lieu da tieu hao: ");
            levelTieuHao = Double.parseDouble(sc.nextLine());
        }


        public double checkNhienLieu() {
            if (getDungTich() == 0) System.out.println("nhien lieu da het !!");
            return getDungTich();
        }


        public void napNhienLieu(Scanner sc) {
            double nl = 0;
            double gia = 0;
            System.out.print("nhien lieu hien tai: " + checkNhienLieu());
            do {
                System.out.print("nhap so nhien lieu muon nap: ");
                nl = Double.parseDouble(sc.nextLine());
                System.out.print("nhap gia/l: ");
                gia = Double.parseDouble(sc.nextLine());
                setGia(gia * nl);
                if (nl + getlevel() > getDungTich()) System.out.println("nhien lieu muon nap vuot qua dung tich");
            } while (nl + getlevel() > getDungTich());
            System.out.println("nap nhien lieu thanh cong !!");
            System.out.println("so tien phai tra la: " + getGia());
        }
    }
}
