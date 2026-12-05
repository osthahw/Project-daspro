package Jobsheet12;
import java.util.Scanner;
public class RekapLaundry24 {
    static void inputLayanan(String[] layanan, int[] hargaPerKg, Scanner sc) {
        System.out.println("\n=== INPUT DATA LAYANAN & HARGA ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg untuk " + layanan[i] + ": Rp");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine(); 
        }
    }
    static void inputData(int[][] data, String[] layanan, Scanner sc) {
        System.out.println("\n=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat cucian Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n==================== REKAP BERAT CUCIAN LAUNDRY (KG) ====================");
        System.out.printf("%-15s | %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf(" | %-9s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        System.out.println("-------------------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s | Rp%-8d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" | %-9d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=========================================================================");
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static void layananTertinggi(int[][] data, String[] layanan) {
        int maxTotal = totalPerLayanan(data, 0);
        int idxMax = 0;

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxTotal) {
                maxTotal = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat cucian tertinggi: "
                + layanan[idxMax] + " (" + maxTotal + " kg)");
    }
    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }
    static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN (" + data[0].length + " HARI) ===");
        int totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;

            System.out.printf("- %-15s (%3d kg x Rp%-6d) = Rp%d\n",
                    layanan[i], beratLayanan, hargaPerKg[i], pendapatanLayanan);
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Total Pendapatan Selama " + data[0].length + " Hari       = Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah layanan: "); 
        int jumlahLayanan = sc.nextInt(); 
        System.out.print("Masukkan jumlah hari: "); 
        int jumlahHari = sc.nextInt(); 
        sc.nextLine(); 
        String[] layanan = new String[jumlahLayanan];   
        int[] hargaPerKg = new int[jumlahLayanan];  
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(layanan, hargaPerKg, sc); 
        inputData(data, layanan, sc); 
        tampilTabel(data, layanan, hargaPerKg); 
        System.out.println("=== TOTAL BERAT PER LAYANAN ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("- " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(data, layanan);
        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1) + " (indeks ke-" + idxSibuk + ")"); 
        hitungPendapatan(data, layanan, hargaPerKg);
        sc.close();
    }
}