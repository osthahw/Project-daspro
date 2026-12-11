package pertemuan15;
import java.util.Scanner;
public class Pegawai_24 {

    public static int cariJamTerbanyak(int[] jam) {
        int maks = jam[0];
        for (int j = 1; j < 5; j++) {
            if (jam[j] > maks) {
                maks = jam[j];
            }
        }
        return maks;
    }

    public static String tentukanStatusLembur(int total) {
        String status;
        if (total > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahPegawai, i, j, total;
        String[] nama;
        int[][] jamKerja;
        int[] totalHari;
        int jamTerbanyak, hariMaks;
        String status;

        System.out.print("Jumlah pegawai: ");
        jumlahPegawai = sc.nextInt();
        sc.nextLine(); 

        nama = new String[jumlahPegawai];
        jamKerja = new int[jumlahPegawai][5];
        totalHari = new int[5];

        for (i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            total = 0;
            for (j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jamKerja[i][j] = sc.nextInt();

                while (!(jamKerja[i][j] >= 0 && jamKerja[i][j] <= 12)) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                }

                total += jamKerja[i][j];
                totalHari[j] += jamKerja[i][j];
            }
            sc.nextLine(); 

            jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            status = tentukanStatusLembur(total);

            System.out.println("Nama            : " + nama[i]);
            System.out.println("Total jam kerja : " + total);
            System.out.println("Jam terbanyak   : " + jamTerbanyak);
            System.out.println("Status          : " + status);
        }

        System.out.println("\n=== Total Jam Kerja Seluruh Pegawai ===");
        hariMaks = 0;
        for (j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariMaks]) {
                hariMaks = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: hari ke-" + (hariMaks + 1));
        
        sc.close();
    }
}