package Jobsheet12;

import java.util.Scanner;

public class KubusLimas24 {

    public static int luasPersegi(int s) {
        return s * s;
    }

    public static int volumeKubus(int s) {
        return luasPersegi(s) * s;
    }

    public static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    public static double volumeLimasPersegi(int s, int t) {
        return (luasPersegi(s) * t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU PERHITUNGAN BANGUN RUANG ===");
            System.out.println("1. Hitung Luas Persegi");
            System.out.println("2. Hitung Volume Kubus");
            System.out.println("3. Hitung Luas Permukaan Kubus");
            System.out.println("4. Hitung Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s1 = sc.nextInt();
                    System.out.println("Luas Persegi = " + luasPersegi(s1));
                    break;
                case 2:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s2 = sc.nextInt();
                    System.out.println("Volume Kubus = " + volumeKubus(s2));
                    break;
                case 3:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s3 = sc.nextInt();
                    System.out.println("Luas Permukaan Kubus = " + luasPermukaanKubus(s3));
                    break;
                case 4:
                    System.out.print("Masukkan panjang sisi alas (s): ");
                    int s4 = sc.nextInt();
                    System.out.print("Masukkan tinggi limas (t): ");
                    int t = sc.nextInt();
                    System.out.printf("Volume Limas Persegi = %.2f\n", volumeLimasPersegi(s4, t));
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        sc.close();
    }
}
