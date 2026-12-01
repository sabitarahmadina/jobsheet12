import java.util.Scanner;

public class KubusLimas22 {
    
    //fungsi menghitung luas persegi
    public static int luasPersegi(int s){
        return s * s;
    }

    //fungsi menghitung volume kubus
    public static int volumeKubus(int s){
        return s * s * s;
    }

    //fungsi untuk menghitung luas permukaan kubus
    public static int luasPermukaanKubus(int s){
        return 6 * luasPersegi(s);
    }

    //fungsi untuk menghitung vol limas persegi
    public static double volumeLimasPersegi(int s, int t){
        return (double) luasPersegi(s) * t / 3;
    }

    //fungsi utama program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do{
            System.out.println("===== Menu Bangung Ruang =====");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.println("=================================");

            System.out.println("Masukkan pilihan: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang sisi: ");
                    int s1 = sc.nextInt();
                    System.out.println("Luas Persegi: " + luasPersegi(s1));
                break;
                case 2:
                    System.out.print("Masukkan panjang sisi:");
                    int s2 = sc.nextInt();
                    System.out.println("Volume kubus: " + volumeKubus(s2));
                break;
                case 3:
                    System.out.print("Masukkan panjang sisi:");
                    int s3 = sc.nextInt();
                    System.out.println("Luas Permukaan Kubus: " + luasPermukaanKubus(s3));
                break;
                case 4:
                    System.out.print("Masukkan panjang sisi alas:");
                    int s4 = sc.nextInt();

                    System.out.print("Masukkan tinggi limas:");
                    int tinggi = sc.nextInt();

                    System.out.println("Volume limas persegi:" + volumeLimasPersegi(s4, tinggi));
                break;
                case 0:
                    System.out.println("Program selesai. terima kasih!");
                break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
                break;
            }
        } while(pilihan != 0);

        sc.close();
    }
}
