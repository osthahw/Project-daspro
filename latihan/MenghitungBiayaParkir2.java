package latihan;
import java.util.Scanner;
public class MenghitungBiayaParkir2 {
    public static void main(String[] args) {
        Scanner ostha = new Scanner(System.in);
        int jenisKendaraan;
        int biaya = 0;
        int lamaParkir;
        String jenis = "";

        System.out.println("1. Motor, 2. Mobil, 3. Bus");
        System.out.print("Jenis Kendaraan (1-3):");
        jenisKendaraan = ostha.nextInt();
        
        if (jenisKendaraan < 1 || jenisKendaraan > 3) {
            System.out.println("Jenis kendaraan tidak tersedia");
        }
        System.out.print("Masukkan lama parkir (jam): ");
        lamaParkir = ostha.nextInt();
        switch (jenisKendaraan) {
            case 1:
                jenis = "Motor";
                if (lamaParkir <= 2) {
                    biaya = 3000;
                } else {
                    biaya = 5000;
                }
                break;
            case 2:
                jenis = "Mobil";
                if (lamaParkir <= 2) {
                    biaya = 5000;
                } else {
                    biaya = 10000;
                }
                break;
            case 3:
                jenis = "Bus";
                if (lamaParkir <= 2) {
                    biaya = 10000;
                } else {
                    biaya = 20000;
                }
                break;
        }  
        System.out.println("Jenis Kendaraan: " + jenis);
        System.out.println("Biaya Parkir: " + biaya);
    }
}