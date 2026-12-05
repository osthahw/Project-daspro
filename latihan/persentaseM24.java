import java.util.Scanner;
public class persentaseM24 {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int n, kehadiranMahasiswa,totKehadiran=0,kehadiranTertinggi=-1,kehadiranTerendah=101,layakUAS=0,gugurUAS=0;
        System.out.print("Masukkan jumlah mahasiswa: ");
        n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            do {
                System.out.print("Masukkan kehadiran mahasiswa ke-" + i + " (0-100):");
                kehadiranMahasiswa = input.nextInt();

                if (kehadiranMahasiswa < 0 || kehadiranMahasiswa > 100) {
                    System.out.println("Persentase harus 0 - 100. gagal");
                }
            } while  (kehadiranMahasiswa < 0 || kehadiranMahasiswa > 100);

            totKehadiran += kehadiranMahasiswa;

            if (kehadiranMahasiswa > kehadiranTertinggi) {
                kehadiranTertinggi = kehadiranMahasiswa;
            }
            if (kehadiranMahasiswa < kehadiranTerendah) {
                kehadiranTerendah = kehadiranMahasiswa;
            }
            if (kehadiranMahasiswa >=80) {
                layakUAS++;
            } else {
                gugurUAS++;
            }
        }
            double rataRata = (double) totKehadiran / n;

            System.out.println("Rata-rata kehadiran : " + rataRata);
            System.out.println("Kehadiran tertinggi : " + kehadiranTertinggi);
            System.out.println("Kehadiran terendah  : " + kehadiranTerendah);
            System.out.println("Layak UAS >80       : " + layakUAS);
            System.out.println("Gugur UAS           : " + gugurUAS);
    }   
}

