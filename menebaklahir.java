package tugas_pbo7;

import java.util.Scanner;

public class menebaklahir {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        TebakLahir t = new TebakLahir();

        System.out.print("Masukkan bulan lahir (1–12): ");
        int bulan = sc.nextInt();

        System.out.print("Masukkan tanggal lahir (1–31): ");
        int tanggal = sc.nextInt();

        int hasil = t.hitungKode(bulan, tanggal);
        System.out.println("Kode lahir = " + hasil);
    }

}