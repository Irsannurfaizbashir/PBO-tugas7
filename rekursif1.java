
package tugas_pbo7;

public class rekursif1 {
    void cetakMundur(int n) {
        if (n == 0) {
            return; 
        }

        System.out.println(n);

        cetakMundur(n - 1);
    }
}
