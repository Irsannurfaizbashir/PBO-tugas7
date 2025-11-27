package tugas_pbo7;

public class Akademik {
    public static void main(String[] args) {

        Dosen d = new Dosen("Pak Tono");
        mahasiswa_civitas m = new mahasiswa_civitas("Irsan");
        staff s = new staff("Bu Nisa");

        System.out.println("=== Data Civitas Akademika Fakultas Teknik ===");
        d.tampil();
        System.out.println();
        m.tampil();
        System.out.println();
        s.tampil();
    }
}
