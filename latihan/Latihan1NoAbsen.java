// Nama  : [Isi Nama Lengkap Anda]
// NIM   : [Isi NIM Anda]
// Kelas : [Isi Kelas Anda]
// Paket : Latihan C

import java.util.Scanner;

public class Latihan1NoAbsen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah mahasiswa : ");
        int n = input.nextInt();

        int kehadiran;
        int totalKehadiran = 0;
        int tertinggi = -1;
        int terendah = 101;
        int layakUAS = 0;
        int gugurUAS = 0;

        for (int i = 1; i <= n; i++) {
            do {
                System.out.print("Kehadiran mahasiswa ke-" + i + " (%) : ");
                kehadiran = input.nextInt();

                if (kehadiran < 0 || kehadiran > 100) {
                    System.out.println("Persentase harus 0-100. Ulangi input!");
                }
            } while (kehadiran < 0 || kehadiran > 100);

            totalKehadiran += kehadiran;

            if (kehadiran > tertinggi) {
                tertinggi = kehadiran;
            }
            if (kehadiran < terendah) {
                terendah = kehadiran;
            }

            if (kehadiran >= 80) {
                layakUAS++;
            } else {
                gugurUAS++;
            }
        }

        double rataRata = (double) totalKehadiran / n;

        System.out.println("Rata-rata kehadiran : " + rataRata);
        System.out.println("Kehadiran tertinggi : " + tertinggi);
        System.out.println("Kehadiran terendah  : " + terendah);
        System.out.println("Layak UAS (>= 80)   : " + layakUAS);
        System.out.println("Gugur UAS           : " + gugurUAS);

        input.close();
    }
}

