import java.util.Scanner;

public class BankSampah22 {
    static Scanner sc = new Scanner(System.in);

    // Fungsi untuk menginput berat setoran setiap nasabah
    public static double[] inputSetoran(int n) {

        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }

        return setoran;
    }

    // Fungsi untuk menampilkan berat setoran setiap nasabah
    public static void tampilSetoran(double[] setoran) {

        System.out.println("\n===== DATA SETORAN NASABAH =====");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    // Fungsi untuk menghitung total berat seluruh setoran
    public static double totalSetoran(double[] setoran) {

        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }

        return total;
    }

    // Fungsi untuk menghitung saldo setiap nasabah
    public static double hitungSaldo(double berat, double hargaPerKg) {

        double saldo = berat * hargaPerKg;

        return saldo;
    }

    // Fungsi untuk mencari nasabah dengan setoran terbanyak
    public static int nasabahTerbanyak(double[] setoran) {

        int indeksTerbesar = 0;

        for (int i = 1; i < setoran.length; i++) {

            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }

        return indeksTerbesar;
    }

    // Fungsi utama program
    public static void main(String[] args) {

        System.out.println("===== PROGRAM BANK SAMPAH =====");

        // Memasukkan jumlah nasabah
        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        // Memanggil fungsi inputSetoran
        double[] dataSetoran = inputSetoran(n);

        // Memanggil fungsi tampilSetoran
        tampilSetoran(dataSetoran);

        // Menghitung dan menampilkan total setoran
        double total = totalSetoran(dataSetoran);

        System.out.println("\nTotal seluruh setoran: " + total + " kg");

        // Menghitung dan menampilkan saldo setiap nasabah
        System.out.println("\n===== SALDO NASABAH =====");

        double hargaPerKg = 3000;

        for (int i = 0; i < dataSetoran.length; i++) {

            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);

            System.out.println("Saldo nasabah ke-" + (i + 1) + ": Rp " + saldo);
        }

        // Mencari nasabah dengan setoran terbanyak
        int terbesar = nasabahTerbanyak(dataSetoran);

        System.out.println("\n===== SETORAN TERBANYAK =====");
        System.out.println("Nasabah dengan setoran terbanyak: Nasabah ke-" + (terbesar + 1));
        System.out.println("Berat setoran: " + dataSetoran[terbesar] + " kg");

        sc.close();
    }
}
