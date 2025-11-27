//Class adalah blueprint (cetak biru).
//Object adalah hasil nyata dari class.
//Object dibuat menggunakan keyword new.
package tugas_pbo7;

public class mainmobil {
    public static void main(String[] args) {
    Classmobil mobil1 = new Classmobil();

        mobil1.nama = "Redbull";
        mobil1.warna = "Hitam";
        mobil1.tahun = 2020;
        mobil1.info();
    }
}
