package latihan;
import java.util.Scanner;
public class pemesananTiket {
    public static void main(String[] args) {
        Scanner ostha = new Scanner(System.in);
        String kendaraan;
        int usia;
        double persenDiskon =0;
        int diskon;
        int totalBayar;
        int hargaDasar = 0;

        System.out.println("Plihan kendaraan:");
        System.out.println("Bus/Kereta/Pesawat");
        System.out.print("Masukkan jenis kendaraan: ");
        kendaraan = ostha.nextLine();

        switch (kendaraan.toLowerCase()) {
            case "bus":
                hargaDasar = 50000;
                break;
            case "kereta":
                hargaDasar = 100000;
                break;
            case "pesawat":
                hargaDasar = 500000;
                break;
            default:
                System.out.println("Jenis kendaraan tidak tersedia");
                break;
            }
            System.out.print("Masukkan usia penumpang : ");
            usia = ostha.nextInt();

            if ( usia <0) {
            System.out.print("usia tidak valid");
            }

            if (usia < 12) {
                persenDiskon = 0.3;
            } else if (usia >= 12 && usia <= 59) {
                persenDiskon = 0;
            } else if (usia >= 60) {
                persenDiskon = 0.5;
            }

            diskon = (int) (hargaDasar * persenDiskon);
            totalBayar = (int) (hargaDasar - diskon);
            System.out.println("Kendaraan : "+ kendaraan);
            System.out.println("Harga dasar : "+ hargaDasar);
            System.out.println("Diskon : " +persenDiskon+ "% (Rp " + diskon + ")");
            System.out.println("Total bayar : Rp." + totalBayar);
    }

}
        

        
        
    