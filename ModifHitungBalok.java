import java.util.Scanner;

public class ModifHitungBalok {
    // Fungsi menghitung luas persegi panjang
    static int hitungLuas(int p, int l) {
        int luas = p * l;
        return luas;
    }

    // Fungsi menghitung volume balok
    static int hitungVolume(int tinggi, int p, int l) {
        int volume = hitungLuas(p, l) * tinggi;
        return volume;
    }

    // Modifikasi nomor 4:
    // Fungsi menghitung luas permukaan balok
    static int hitungLuasPermukaanBalok(
            int p, int l, int t) {

        return 2 * (
            hitungLuas(p, l)
            + hitungLuas(p, t)
            + hitungLuas(l, t)
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Data tiga balok
        int[][] balok = {
            {4, 3, 5},
            {6, 4, 3},
            {8, 5, 2}
        };

        for (int i = 0; i < balok.length; i++) {

            int p = balok[i][0];
            int l = balok[i][1];
            int t = balok[i][2];

            System.out.println("\n=== BALOK "
                    + (i + 1) + " ===");

            System.out.println("Panjang: " + p);
            System.out.println("Lebar: " + l);
            System.out.println("Tinggi: " + t);

            System.out.println("Luas persegi panjang: "
                    + hitungLuas(p, l));

            System.out.println("Volume balok: "
                    + hitungVolume(t, p, l));

            System.out.println("Luas permukaan balok: "
                    + hitungLuasPermukaanBalok(p, l, t));
        }

        sc.close();
    }
}
