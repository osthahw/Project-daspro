package latihan;
import java.util.Scanner;

public class nilaiUjian24 {
    public static void main(String[] args) {
    Scanner ostha = new Scanner(System.in);
    
    int jenisUjian;
    int nilaiUjian;
    String namaUjian;
    String status;

    System.out.println("Jenis Ujian: 1. UTS, 2. UAS, 3. Praktikum");
    jenisUjian = ostha.nextInt();
    System.out.print("Masukkan nilai ujian (0-100): ");
    nilaiUjian = ostha.nextInt();

    if (jenisUjian == 1) {
        namaUjian = "UTS";
        if (nilaiUjian > 70) {
            status = "Lulus";
        } else if (nilaiUjian > 50) {
            status = "Remedial";
        } else {
            status = "Tidak Lulus";
        } 
    }
    else if (jenisUjian == 2) {
        namaUjian = "UAS";
        if (nilaiUjian > 75) {
            status = "Lulus";
        } else if (nilaiUjian > 60) {
            status = "Remedial";
        } else {
            status = "Tidak Lulus";
        } 
    }
    else if (jenisUjian == 3) {
        namaUjian = "Praktikum";
        if (nilaiUjian > 80) {
            status = "Lulus";
        } else if (nilaiUjian > 65) {
            status = "Remedial";
        } else {
            status = "Tidak Lulus";
        } 
    }
    else {
        namaUjian = "Tidak valid";
        status = " Jenis ujian tidak tersedia";
    } 
        System.out.println("Jenis Ujian: " + namaUjian);
        System.out.println("status: " + status);
          
    
    }
}
