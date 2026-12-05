package latihan;
import java.util.Scanner;

public class diskonBelanja24 {
    public static void main(String[] args) {
        Scanner ostha = new Scanner(System.in);
        int jenisMember;
        double totalBelanja;
        int diskon;
        double potongan;
        double totBayar;

        System.out.println("1. Member, 2. Non Member, 3. VIP");
        System.out.print("Pilih jenis pelanggan (1/2/3):");
        jenisMember = ostha.nextInt();

        System.out.print("Masukkan total belanja Rp: ");
        totalBelanja = ostha.nextDouble();
        
        switch (jenisMember) {
            case 1:
                diskon = (totalBelanja > 500000) ? 10 : 5;
                break;
            case 2:
                diskon = (totalBelanja > 1000000) ? 5 : 0;
                break;
            case 3:
                diskon = (totalBelanja > 2000000) ? 20 : 15;
                break;
            default:
                System.out.println("Jenis pelanggan tidak tersedia");
                return;
        }
        potongan = totalBelanja * diskon / 100;
        totBayar = totalBelanja - potongan;

    System.out.println("Total Belanja: Rp" + totalBelanja);
    System.out.println("Diskon: " + diskon + "%");  
    System.out.println("Potongan: Rp" + potongan);

    }






        
       
}
