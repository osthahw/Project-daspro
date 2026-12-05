package latihan;
import java.util.Scanner;

public class organisasi {
    public static void main(String[] args) {
        Scanner ostha = new Scanner(System.in);
        int semester,organisasi;
        double IPK;
        String jenis ="",KTM,nama;

        System.out.print("Masukkan nama mahasiswa :");
        nama = ostha.nextLine();
        System.out.print("Masukkan semester mahasiswa : ");
        semester = ostha.nextInt();
        System.out.print("Masukkan IPK mahasiswa");
        IPK = ostha.nextDouble();
        System.out.println("Pilihan organisasi :");
        System.out.println("1.BEM");
        System.out.println("2.HIMA");
        System.out.println("3.UKM");
        System.out.print("Pililah organisasi : ");
        organisasi = ostha.nextInt();

        switch ("organisasi") {
            case "1":
                System.out.println("Pilihan: BEM");
                if (semester >= 2) {
                    if (IPK >= 3.00) {
                        System.out.println("Status: diterima");
                    }else{
                        System.out.println("Status: ditolak");
                    }
                }else{
                    System.out.println("Status: ditolak");
                }
                break;
            case "2":
                System.out.println("Pilihan: BEM");
                if (semester >= 1) {
                    if (IPK >= 2.75) {
                        System.out.println("Status: diterima");
                    }else{
                        System.out.println("Status: ditolak");
                    }
                }else{
                    System.out.println("Status: ditolak");
                }
                break;
            case "3":
                System.out.println("Pilihan: KTM");
                if (semester >= 1) {
                    System.out.println("Memiliki KTM? (ya/tidak)");
                    ostha.nextLine();
                    KTM = ostha.nextLine();
                    if (KTM.equalsIgnoreCase("ya")) {
                        System.out.println("Status: diterima");
                    }else{
                        System.out.println("Status: ditolak (tidak memiliki ktm)");
                    }
                }else{
                    System.out.println("Status: ditolak");
                }
                break;
            default:
                System.out.println("Pilihan organisasi tidak valid");

        }

    }
    
}
