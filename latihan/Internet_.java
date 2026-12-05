import java.util.Scanner;

public class Internet_<NomorAbsen> {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalPelanggan = 0;
        int jumlahLayak = 0;
        int jumlahTidakLayak = 0;
        String lanjut;

        do {
            System.out.print("Nama pelanggan: ");
            String nama = input.nextLine();

            int ujiGagal = 0;
            int ujiBerhasil = 0;
            double totalKecepatanBerhasil = 0;

            for (int i = 1; i <= 5; i++) {
                double kecepatan;
                while (true) {
                    System.out.print("Kecepatan uji " + i + ": ");
                    kecepatan = input.nextDouble();

                    if (kecepatan < 0) {
                        System.out.println("Data tidak valid, ulangi!");
                    } else {
                        break;
                    }
                }

                if (kecepatan == 0) {
                    ujiGagal++;
                } else {
                    ujiBerhasil++;
                    totalKecepatanBerhasil += kecepatan;
                }
            }

            double rataRata = (ujiBerhasil > 0) ? (totalKecepatanBerhasil / ujiBerhasil) : 0.0;
            String status = (rataRata >= 20) ? "LAYAK" : "TIDAK LAYAK";

            System.out.println("Uji gagal    : " + ujiGagal);
            System.out.println("Rata-rata    : " + rataRata);
            System.out.println("Status       : " + status);

            totalPelanggan++;
            if (status.equals("LAYAK")) {
                jumlahLayak++;
            } else {
                jumlahTidakLayak++;
            }

            System.out.print("Tambah pelanggan? (y/t): ");
            lanjut = input.next();
            input.nextLine(); // Membersihkan karakter newline setelah next()
            System.out.println();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("=== Rekapitulasi ===");
        System.out.println("Jumlah pelanggan : " + totalPelanggan);
        System.out.println("Jumlah layak     : " + jumlahLayak);
        System.out.println("Jumlah tidak layak: " + jumlahTidakLayak);

        input.close();
    }
}
    

