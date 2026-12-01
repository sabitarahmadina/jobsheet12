public class ModifPengunjung {
    // Nomor 1 dan 2: Fungsi varargs
    static void daftarPengunjung(String... namaPengunjung) {

        System.out.println("Daftar Nama Pengunjung:");

        // Nomor 2a: Perulangan for-each
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Nomor 3: Fungsi dengan nomor meja
    static void daftarMeja(int nomorMeja,
            String... namaPengunjung) {

        System.out.println("\nNomor Meja: " + nomorMeja);

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Nomor 4: Fungsi menghitung total belanja
    static int hitungTotalBelanja(int... harga) {

        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {

        // Nomor 1: Memanggil tanpa argumen
        System.out.println("=== TANPA ARGUMEN ===");
        daftarPengunjung();

        // Pemanggilan dengan satu argumen
        System.out.println("\n=== SATU ARGUMEN ===");
        daftarPengunjung("Andi");

        // Pemanggilan dengan beberapa argumen
        System.out.println("\n=== BEBERAPA ARGUMEN ===");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        // Nomor 2b: Mengirim array
        System.out.println("\n=== MENGGUNAKAN ARRAY ===");

        String[] tamu = {"Ali", "Budi", "Citra"};

        daftarPengunjung(tamu);

        // Nomor 3: Menggunakan nomor meja
        System.out.println("\n=== DAFTAR MEJA ===");

        daftarMeja(5, "Ali", "Budi", "Citra");

        // Nomor 4: Menghitung total belanja
        System.out.println("\n=== TOTAL BELANJA ===");

        System.out.println("1 argumen: Rp "
                + hitungTotalBelanja(10000));

        System.out.println("3 argumen: Rp "
                + hitungTotalBelanja(10000, 15000, 20000));

        System.out.println("5 argumen: Rp "
                + hitungTotalBelanja(
                    10000, 15000, 20000, 25000, 30000));
    }
}
