package pertemuan15;
import java.util.Scanner;
public class Internet24 {

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        double rata;

        if (jumlahBerhasil > 0) {
            for (int i = 0; i < hasilUji.length; i++) {
                total += hasilUji[i];
            }
            rata = total / jumlahBerhasil;
        } else {
            rata = 0;
        }
        return rata;
    }

    public static String tentukanStatus(double rata) {
        String status;
        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int i, jumlahGagal;
        double rataRata;
        String status;

        jumlahGagal = 0;
        for (i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        rataRata = hitungRataRata(hasilUji, jumlahGagal);
        status = tentukanStatus(rataRata);

        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata        : " + rataRata + " Mbps");
        System.out.println("Status           : " + status);

        sc.close();
    }
}
