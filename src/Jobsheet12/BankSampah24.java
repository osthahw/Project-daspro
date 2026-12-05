package Jobsheet12;

import java.util.Scanner;

public class BankSampah24 {

    public static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("=== DAFTAR SETORAN NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : %.2f kg\n", (i + 1), setoran[i]);
        }
    }

    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    public static int nasabahTerbanyak(double[] setoran) {
        int idxTerbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbanyak]) {
                idxTerbanyak = i;
            }
        }
        return idxTerbanyak;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double HARGA_PER_KG = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            sc.close();
            return;
        }

        double[] dataSetoran = inputSetoran(n, sc);
        tampilSetoran(dataSetoran);

        System.out.println("=== SALDO SETIAP NASABAH (Rp3.000/kg) ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d : Rp%.0f\n", (i + 1), saldo);
        }

        double totalBerat = totalSetoran(dataSetoran);
        int idxMax = nasabahTerbanyak(dataSetoran);

        System.out.println("=== RINGKASAN BANK SAMPAH ===");
        System.out.printf("Total berat setoran seluruh nasabah : %.2f kg\n", totalBerat);
        System.out.printf("Nasabah dengan setoran terbanyak    : Nasabah ke-%d (%.2f kg)\n",
                (idxMax + 1), dataSetoran[idxMax]);

        sc.close();
    }
}
