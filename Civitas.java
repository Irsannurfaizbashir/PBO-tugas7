
package tugas_pbo7;

public class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampil() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
}
