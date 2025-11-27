import java.util.Scanner;

public class hitunggaji {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        char golongan = input.next().toUpperCase().charAt(0);
        System.out.print("Masukkan jumlah jam lembur: ");
        int jamLembur = input.nextInt();
        double gajiPokok = 0, gajiLembur = 0;
        if (golongan == 'A') {
            gajiPokok = 5000000;
        } else if (golongan == 'B') {
            gajiPokok = 6500000;
        } else if (golongan == 'C') {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid!");
            System.exit(0);
        }
        double persentaseLembur;
        if (jamLembur == 1)
            persentaseLembur = 0.30;
        else if (jamLembur == 2)
            persentaseLembur = 0.32;
        else if (jamLembur == 3)
            persentaseLembur = 0.34;
        else if (jamLembur == 4)
            persentaseLembur = 0.36;
        else if (jamLembur >= 5)
            persentaseLembur = 0.38;
        else
            persentaseLembur = 0;

        gajiLembur = gajiPokok * persentaseLembur;
        double total = gajiPokok + gajiLembur;

        System.out.println("\n=== HASIL PERHITUNGAN GAJI ===");
        System.out.println("Golongan Karyawan : " + golongan);
        System.out.println("Gaji Pokok        : Rp " + String.format("%,.0f", gajiPokok));
        System.out.println("Jam Lembur        : " + jamLembur + " Jam");
        System.out.println("Gaji Lembur       : " + String.format("%,.0f", gajiLembur));
        System.out.println("==================================");
        System.out.println("Total Penghasilan : Rp " + String.format("%,.0f", total));

        input.close();
    }
}
