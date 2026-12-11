package pertemuan15;
import java.util.Scanner;
public class NilaiMhs24 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na;
        na = 0.35 * kuis + 0.15 * uts
           + 0.30 * uas + 0.20 * rataTugas;
        return na;
    }

    public static String tentukanStatus(double na) {
        String status;
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama, status;
        double kuis, uts, uas, totalTugas, rataTugas, na;
        double[] tugas = new double[5];
        int i, jumlahMhs, jumlahLulus, jumlahTidakLulus;
        char tambah;

        jumlahMhs = 0;
        jumlahLulus = 0;
        jumlahTidakLulus = 0;

        do {
            System.out.print("\nNama mahasiswa: ");
            nama = sc.nextLine();

            System.out.print("Nilai Kuis: ");
            kuis = sc.nextDouble();
            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai Kuis: ");
                kuis = sc.nextDouble();
            }

            System.out.print("Nilai UTS: ");
            uts = sc.nextDouble();
            while (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UTS: ");
                uts = sc.nextDouble();
            }

            System.out.print("Nilai UAS: ");
            uas = sc.nextDouble();
            while (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UAS: ");
                uas = sc.nextDouble();
            }

            totalTugas = 0;
            i = 0;
            while (i < 5) {
                System.out.print("Nilai Tugas " + (i + 1) + ": ");
                tugas[i] = sc.nextDouble();
                if (tugas[i] >= 0 && tugas[i] <= 100) {
                    totalTugas += tugas[i];
                    i++;
                } else {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            }
            rataTugas = totalTugas / 5;

            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);

            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : " + na);
            System.out.println("Status      : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.next().charAt(0);
            sc.nextLine(); 

        } while (tambah == 'y');

        System.out.println("\n=== Rekap ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}