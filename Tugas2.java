import java.util.Scanner;

public class Tugas2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = input.nextDouble();

        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = input.nextInt();

        // Memulai fungsi rekursif dari tahap ke-1
        double hargaAkhir = hitungDiskon(hargaAwal, 1, jumlahTahap);

        // Mencetak harga akhir menggunakan println biasa
        System.out.println("Harga akhir: Rp" + hargaAkhir);

        input.close();
    }

    // Fungsi rekursif untuk menghitung diskon 10% per tahap
    static double hitungDiskon(double harga, int tahap, int totalTahap) {
        // Base Case: Berhenti jika pencacah tahap sudah melebihi total tahapan diskon
        if (tahap > totalTahap) {
            return harga;
        } else {
            // Mengurangi harga sebesar 10% (harga baru = 90% dari harga sebelumnya)
            double hargaBaru = harga * 0.90;

            // Mencetak rincian harga pada tahap saat ini menggunakan println biasa
            System.out.println("Harga setelah diskon tahap " + tahap + ": Rp" + hargaBaru);

            // Recursion Call: Lanjut ke tahap berikutnya dengan membawa hargaBaru
            return hitungDiskon(hargaBaru, tahap + 1, totalTahap);
        }
    }
}