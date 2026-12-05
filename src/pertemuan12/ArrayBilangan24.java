//Percobaan 1 (uji wajibtambahan)
//bil[0], bil[1], bil[2], bil[3]
//24 ; 32 ; −(1+(24 mod 7)) ; 20+(24 mod 15) = 24, 32, -4, 29
package pertemuan12;
import java.util.Arrays;

public class ArrayBilangan24 {
    public static void main(String[] args) {
       int[] bil = {24, 32, -4, 29};

        for (int i = 0; i <= 4; i++) {
            System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2)); 
        }

        for (int nilai : bil) {
            System.out.println(nilai);
        }

        System.out.println(Arrays.toString(bil));
    }
}



