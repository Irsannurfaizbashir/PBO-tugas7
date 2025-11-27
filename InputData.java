package tugas_pbo7;

import java.util.Scanner;

public class InputData {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Nama  : ");
        String nama = sc.nextLine();

        System.out.print("Masukkan NPM   : ");
        String npm = sc.nextLine();

        System.out.print("Masukkan Kelas : ");
        String kelas = sc.nextLine();

        mhs m = new mhs(nama, npm, kelas);

        m.tampilkan();
    }
}
