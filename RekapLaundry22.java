import java.util.Scanner;

public class RekapLaundry22 {
    static Scanner sc = new Scanner(System.in);

    // Array untuk menyimpan nama layanan
    static String[] namaLayanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };

    // Array untuk menyimpan harga setiap layanan
    static int[] harga = {
        6000, 8000, 5000, 12000
    };

    // Array untuk menyimpan nama hari
    static String[] hari = {
        "Senin", "Selasa", "Rabu",
        "Kamis", "Jumat", "Sabtu"
    };

    // Fungsi untuk menginput berat cucian
    public static int[][] inputData() {

        int[][] data = new int[4][6];

        System.out.println("===== INPUT DATA BERAT CUCIAN =====");

        for (int i = 0; i < data.length; i++) {

            System.out.println("\nLayanan: " + namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {

                System.out.print("Berat cucian hari " + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }

        return data;
    }

    // Fungsi untuk menampilkan seluruh data dalam bentuk tabel
    public static void tampilData(int[][] data) {

        System.out.println("\n========== REKAP BERAT CUCIAN ==========");

        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-10s", hari[j]);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {

            System.out.printf("%-18s", namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }

            System.out.println();
        }
    }

    // Fungsi untuk menghitung total berat satu layanan
    public static int totalPerLayanan(int[][] data, int idxLayanan) {

        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    // Fungsi untuk mencari layanan dengan berat cucian tertinggi
    public static void layananTerbanyak(int[][] data) {

        int indeksTerbesar = 0;
        int totalTerbesar = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {

            int total = totalPerLayanan(data, i);

            if (total > totalTerbesar) {
                totalTerbesar = total;
                indeksTerbesar = i;
            }
        }

        System.out.println("\n===== LAYANAN DENGAN CUCIAN TERTINGGI =====");
        System.out.println("Nama layanan: " + namaLayanan[indeksTerbesar]);
        System.out.println("Total berat: " + totalTerbesar + " kg");
    }

    // Fungsi untuk mencari hari dengan total cucian terbesar
    public static int hariTersibuk(int[][] data) {

        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {

            int total = 0;

            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }

            if (total > totalTerbesar) {
                totalTerbesar = total;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    // Fungsi untuk menghitung pendapatan setiap layanan
    public static void hitungPendapatan(int[][] data) {

        int totalPendapatan = 0;

        System.out.println("\n===== PENDAPATAN SETIAP LAYANAN =====");

        for (int i = 0; i < data.length; i++) {

            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            System.out.println(namaLayanan[i] + ": Rp " + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("------------------------------------");
        System.out.println("Total pendapatan: Rp " + totalPendapatan);
    }

    // Fungsi utama program
    public static void main(String[] args) {

        int[][] data = inputData();

        tampilData(data);

        System.out.println("\n===== TOTAL BERAT SETIAP LAYANAN =====");

        for (int i = 0; i < data.length; i++) {

            System.out.println(namaLayanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTerbanyak(data);

        int hariSibuk = hariTersibuk(data);

        System.out.println("\n===== HARI TERSIBUK =====");
        System.out.println("Hari: " + hari[hariSibuk]);

        int totalHari = 0;

        for (int i = 0; i < data.length; i++) {
            totalHari += data[i][hariSibuk];
        }

        System.out.println("Total cucian: " + totalHari + " kg");

        hitungPendapatan(data);

        sc.close();
    }
}
