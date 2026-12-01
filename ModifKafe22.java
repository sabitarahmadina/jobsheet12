import java.util.Scanner;

public class ModifKafe22 {
    // =====================================
    // PERCOBAAN 1 - FUNGSI TANPA PARAMETER
    // =====================================

    // Nomor 1: Fungsi Menu tanpa parameter
    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 16.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    // Nomor 2: Fungsi tanpa parameter yang mengembalikan nilai
    public static int jumlahMenu() {
        return 6;
    }

    // =====================================
    // PERCOBAAN 2 - FUNGSI DENGAN PARAMETER
    // =====================================

    // Nomor 3 dan 4: Parameter nama, member, dan jam kunjung
    public static void Menu(String namaPelanggan,
            boolean isMember, int jamKunjung) {

        System.out.println("\nSelamat datang, "
                + namaPelanggan + "!");

        if (isMember) {
            System.out.println(
                "Anda adalah member, dapatkan diskon 10%!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println(
                "Happy Hour! Diskon 20% untuk semua minuman");
        }

        Menu();
    }

    // Nomor 5: Fungsi ubahNama
    public static void ubahNama(String nama) {
        nama = "Tamu";
        System.out.println("Di dalam fungsi: " + nama);
    }

    // =====================================
    // PERCOBAAN 3 - NILAI KEMBALIAN
    // =====================================

    // Nomor 6: Menghitung total harga satu jenis menu
    public static int hitungTotalHargaNoAbsen(
            int pilihanMenu, int banyakItem) {

        int[] hargaItems = {
            15000, 20000, 22000,
            12000, 16000, 18000
        };

        if (pilihanMenu < 1 || pilihanMenu > 6) {
            return 0;
        }

        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    // Nomor 7: Menghitung diskon
    public static int hitungDiskon(
            int total, String kodePromo, boolean isMember) {

        int diskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon += total * 50 / 100;

        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon += total * 30 / 100;

        } else if (!kodePromo.equalsIgnoreCase("TIDAK")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += total * 10 / 100;
        }

        return diskon;
    }

    // =====================================
    // FUNGSI MAIN
    // =====================================

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Percobaan 1 - Nomor 2
        // Memanggil Menu sebanyak tiga kali

        System.out.println("=== PERCOBAAN 1 ===");

        Menu();
        Menu();
        Menu();

        System.out.println("Jumlah menu: " + jumlahMenu());

        // Percobaan 2 - Nomor 4
        // Input nama, status member, dan jam kunjung

        System.out.println("\n=== PERCOBAAN 2 ===");

        System.out.print("Nama pelanggan: ");
        String nama = sc.nextLine();

        System.out.print("Apakah member? (y/n): ");
        char member = sc.next().charAt(0);

        boolean isMember = (member == 'y' || member == 'Y');

        System.out.print("Jam kunjung: ");
        int jam = sc.nextInt();

        Menu(nama, isMember, jam);

        // Percobaan 2 - Nomor 5
        System.out.println("\n=== UBAH NAMA ===");

        String namaAwal = "Andi";

        ubahNama(namaAwal);

        System.out.println("Di main: " + namaAwal);

        // Percobaan 3 - Nomor 3
        // Memesan lebih dari satu jenis menu

        System.out.println("\n=== PEMESANAN KAFE ===");

        int totalBayar = 0;

        while (true) {

            System.out.print(
                "Masukkan nomor menu (0 untuk selesai): ");

            int pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah pesanan: ");
            int jumlah = sc.nextInt();

            if (jumlah <= 0) {
                System.out.println("Jumlah pesanan tidak valid");
                continue;
            }

            int subtotal = hitungTotalHargaNoAbsen(
                    pilihanMenu, jumlah);

            totalBayar += subtotal;

            System.out.println("Subtotal: Rp " + subtotal);
        }

        System.out.println("Total harga: Rp " + totalBayar);

        // Percobaan 3 - Nomor 4
        // Menghitung diskon

        sc.nextLine();

        System.out.print("Masukkan kode promo (atau TIDAK): ");
        String kode = sc.nextLine();

        System.out.print("Apakah member? (y/n): ");
        char status = sc.next().charAt(0);

        boolean memberDiskon =
                (status == 'y' || status == 'Y');

        int diskon = hitungDiskon(
                totalBayar, kode, memberDiskon);

        int totalAkhir = totalBayar - diskon;

        System.out.println("Besar diskon: Rp " + diskon);
        System.out.println("Total yang harus dibayar: Rp "
                + totalAkhir);

        sc.close();
    }
}
