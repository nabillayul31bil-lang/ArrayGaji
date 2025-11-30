import java.util.Scanner;

public class ArrayGaji {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            //Array Gaji Sesuai Golongan
            int[] gajiPokok = {5000000, 6500000, 9500000};

            //Array Persenan Lembur
            int[] persenanLembur = {30, 32, 34, 36, 38};

            System.out.print("Masukan golongan (A/B/C) : ");
            String golongan = input.next().toUpperCase();

            System.out.print("Input Jam Lembur : ");
            int jam = input.nextInt();

            int indexGol = -1;

            //Menentukan index array berdasarkan golongan
            if (golongan.equals("A")) {
                indexGol = 0;
           
            }else if (golongan.equals("B")) {
                indexGol = 1;

            }else if (golongan.equals("C")) {
                indexGol = 2;

            }else {
                System.out.println("Golongan Tidak Valid");
                return;
            }
            
            int gaji = gajiPokok [indexGol];
            int persen;

            //Menentukan persenan lembur berdasarkan jam
            if (jam == 1) {
                persen = persenanLembur[0];
            }else if (jam == 2) {
                persen = persenanLembur[1];
            }else if (jam == 3) {
                persen = persenanLembur[2];  
            }else if (jam == 4) {
                persen = persenanLembur[3];  
            }else if (jam == 5) {
                persen = persenanLembur[4];   
            }else {
                persen = 0;

            }

            //Menghitung Gaji Lembur
            int gajiLembur = gaji + persen / 100;

            //Menghitung Total Gaji
            int totalGaji = gaji + gajiLembur;

            System.out.println("\nHasil Perhitungan Total Gaji");
            System.out.println("Golongan          : " + golongan);
            System.out.println("Gaji Pokok        : " + gajiPokok[indexGol]);
            System.out.println("Jam Lembur        : " + jam);
            System.out.println("Persenan Lembur   : " + persen + "%");
            System.out.println("Gaji Lembur       : " + gajiLembur);
            System.out.println("Total Gaji        : " + totalGaji);
        }

    }
    
}


