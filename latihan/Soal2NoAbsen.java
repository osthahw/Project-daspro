// Nama       : [Isi Nama Anda]
// NIM        : [Isi NIM Anda]
// Kelas      : [Isi Kelas Anda]
// Paket Soal : Kode B

import java.util.Scanner;

public class Soal2NoAbsen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah ruang baca : ");
        int jumlahRuang = input.nextInt();
        System.out.print("Jumlah hari       : ");
        int jumlahHari = input.nextInt();

        if (jumlahRuang <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah ruang dan hari harus > 0.");
        } else {
            int totalSeluruhPengunjung = 0;
            int totalTertinggi = -1;
            int ruangPalingRamai = 1;
            int hariRamai = 0;

            for (int r = 1; r <= jumlahRuang; r++) {
                System.out.println("Ruang " + r);
                int totalPerRuang = 0;

                int h = 1;
                while (h <= jumlahHari) {
                    int pengunjung;
                    do {
                        System.out.print("  Pengunjung hari ke-" + h + " : ");
                        pengunjung = input.nextInt();
                        if (pengunjung < 0) {
                            System.out.println("  Tidak boleh negatif. Ulangi input!");
                        }
                    } while (pengunjung < 0);

                    totalPerRuang += pengunjung;

                    if (pengunjung > 50) {
                        hariRamai++;
                    }

                    h++;
                }

                double rataRataRuang = (double) totalPerRuang / jumlahHari;
                System.out.println("Ruang " + r + " - total: " + totalPerRuang + ", rata-rata per hari: " + rataRataRuang);

                totalSeluruhPengunjung += totalPerRuang;

                // Menggunakan > (bukan >=) agar jika total sama, nomor ruang yang lebih kecil tetap terpilih
                if (totalPerRuang > totalTertinggi) {
                    totalTertinggi = totalPerRuang;
                    ruangPalingRamai = r;
                }
            }

            System.out.println("==============================");
            System.out.println("Total seluruh pengunjung : " + totalSeluruhPengunjung);
            System.out.println("Ruang paling ramai       : " + ruangPalingRamai);
            System.out.println("Hari ramai (> 50)        : " + hariRamai);
        }

        input.close();
    }
}
