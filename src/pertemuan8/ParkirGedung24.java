//Tarif kode 1 = 2.500
// tarif kode 2 = 5.500
// tarif kode 3 = 10.500
// B = 2
// S = 6
package pertemuan8;
import java.util.Scanner;
public class ParkirGedung24 {
    public static void main(String[] args) {
        Scanner ostha = new Scanner(System.in);
        String jenisLayanan;
        int kodeKendaraan;
        double tarif;
        int lamaParkir;
        String status;
        int hargaDasar = 0;
    

        System.out.println("Jenis kendaraan motor");
        System.out.println("1. motor");
        System.out.println("2. mobil");
        System.out.println("3. Truk");
        System.out.print("Pilih jenis kode kendaraan :");
        kodeKendaraan = ostha.nextInt();

        System.out.println("Masukkan jenis layanan    :");
        jenisLayanan = ostha.nextLine();
        System.out.println("Masukkan lama parkir /jam :");
        lamaParkir = ostha.nextInt();
           switch (kodeKendaraan) {
                case 1:
                hargaDasar = 2500;
                break;
                case 2:
                hargaDasar = 5500;
                break;
                case 3:
                hargaDasar = 10500;
                break;


            default:

        System.out.println("input tidak valid");
        System.out.println("kode tidak di kenal");



           }





    }
    
}
