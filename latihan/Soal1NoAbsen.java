// Nama       : [Isi Nama Anda]
// NIM        : [Isi NIM Anda]
// Kelas      : [Isi Kelas Anda]
// Paket Soal : Kode A

import java.util.Scanner;

public class Soal1NoAbsen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah mahasiswa : ");
        int n = input.nextInt();

        int totalNilai = 0;
        int nilaiTertinggi = -1;
        int nilaiTerendah = 101;
        int lulus = 0;
        int tidakLulus = 0;

        for (int i = 1; i <= n; i++) {
            int nilai;
            do {
                System.out.print("Nilai mahasiswa ke-" + i + " : ");
                nilai = input.nextInt();
                if (nilai < 0 || nilai > 100) {
                    System.out.println("Nilai harus 0-100. Ulangi input!");
                }
            } while (nilai < 0 || nilai > 100);

            totalNilai += nilai;

            if (nilai > nilaiTertinggi) {
                nilaiTertinggi = nilai;
            }
            if (nilai < nilaiTerendah) {
                nilaiTerendah = nilai;
            }

            if (nilai >= 60) {
                lulus++;
            } else {
                tidakLulus++;
            }
        }

        double rataRata = (double) totalNilai / n;

        System.out.println("Rata-rata       : " + rataRata);
        System.out.println("Nilai tertinggi : " + nilaiTertinggi);
        System.out.println("Nilai terendah  : " + nilaiTerendah);
        System.out.println("Lulus (>= 60)   : " + lulus);
        System.out.println("Tidak lulus     : " + tidakLulus);

        input.close();
    }
}
